package avaliacoes.avaliacao02.questao05;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// Encapsulamento de contas de poupança
public class ContaPoupanca {

    private int numero;         // número da conta
    private  double saldo;      // saldo corrente da conta

    // Construtor
    public ContaPoupanca(int numero)  throws IllegalArgumentException {
        if (numero <= 0){
            throw new IllegalArgumentException("Número da conta de poupança deve ser positivo!");
        }
        else {
            this.numero = numero;   // inicialização de número de acordo com parâmetro
            this.saldo = 0;         // inicialização de saldo
        }
    }

    // Retorno de número da conta
    public int getNumero() {
        return numero;
    }

    // Retorno de saldo da conta
    public double getSaldo() {
        return saldo;
    }

    // Operação de depósito
    public void depositar(double quantia) throws IllegalArgumentException {
        if (quantia <= 0) {
            throw new IllegalArgumentException("Quantia a ser depositada deve ser um valor positivo!");
        }
        else {
            saldo = saldo + quantia;
        }
    }

    // Atualização de saldo com base em taxa percentual de rendimento
    public void atualizarSaldo(double taxa) {
        if (taxa <= 0) {
            throw new IllegalArgumentException("Taxa de rendimento deve ser um valor positivo!");
        }
        else {
            double rendimento = saldo * (taxa / 100);
            saldo = saldo + rendimento;

            try {
                // abertura de fluxo de escrita de arquivo
                FileWriter fw = new FileWriter("src/avaliacoes/avaliacao02/questao05/historico-" + numero + ".txt", true);
                PrintWriter pw = new PrintWriter(fw);

                pw.println(saldo);          // inclusão de nova linha em arquivo com saldo atualizado

                // fechamento de fluxox de escrita
                pw.close();
                fw.close();
            }
            catch (FileNotFoundException e) {
                System.out.println("Erro ao abrir arquivo para escrita!");
            }
            catch (IOException e) {
                System.out.println("Erro ao realizar operação de escrita em arquivo!");
            }
        }
    }

    static void main(String[] args) {
        ContaPoupanca cp = new ContaPoupanca(50);
        cp.depositar(100);

        double[] taxas = new double[] {0.6202, 0.6624, 0.6698, 0.6701, 0.6738, 0.6718};

        for (int i = 0; i < taxas.length; i++) {
            cp.atualizarSaldo(taxas[i]);
        }
    }

}