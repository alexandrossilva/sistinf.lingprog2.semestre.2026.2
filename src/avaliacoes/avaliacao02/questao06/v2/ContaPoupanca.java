package avaliacoes.avaliacao02.questao06.v2;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.BufferedReader;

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
                FileWriter fw = new FileWriter("src/avaliacoes/avaliacao02/questao06/historico-" + numero + ".txt", true);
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

    // Retorno de total de rendimentos com base em histórico de saldos
    public double getTotalRendimentos() {
        double totalRendimentos = 0;                            // totalizador de rendimentos

        try {
            FileReader fr = new FileReader("src/avaliacoes/avaliacao02/questao06/historico-" + numero + ".txt");
            BufferedReader br = new BufferedReader(fr);

            double saldoAnterior = 0;                           // saldo anterior
            String linha;

            // extração e processamento de linhas do arquivo
            do {
                linha = br.readLine();                          // leitura de enésima linha

                if (linha != null) {                            // se final do arquivo não tiver sido alcançado...
                    double saldo = Double.parseDouble(linha);   // obtenção de enésimo saldo

                    // caso algum saldo anterior já tenha sido extraído...
                    if (saldoAnterior != 0) {
                        // cálculo de enésimo rendimento subtraindo-se enésimo saldo de saldo anterior
                        double rendimento = saldo - saldoAnterior;
                        // atualização de totalizador de rendimentos com o enésimo rendimento
                        totalRendimentos = totalRendimentos + rendimento;
                    }

                    // atualização de saldo anterior (passa a ser o enésimo saldo)
                    saldoAnterior = saldo;
                }
            } while (linha != null);

            // fechamento de fluxos de leitura
            br.close();
            fr.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Erro ao abrir arquivo para leitura!");
        }
        catch (IOException e) {
            System.out.println("Erro ao realizar operação de escrita em arquivo!");
        }

        return totalRendimentos;                                // retorno de totalizador
    }

    static void main(String[] args) {
        ContaPoupanca cp = new ContaPoupanca(50);
        System.out.println(cp.getTotalRendimentos());
    }

}