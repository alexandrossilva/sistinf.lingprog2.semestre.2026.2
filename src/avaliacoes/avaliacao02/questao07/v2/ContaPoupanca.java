package avaliacoes.avaliacao02.questao07.v2;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.ArrayList;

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
                FileWriter fw = new FileWriter("src/avaliacoes/avaliacao02/questao07/historico-" + numero + ".txt", true);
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
        ArrayList<Double> historicoSaldos = new ArrayList<>();  // lista, inicialmente vazia, de saldos

        try {
            FileReader fr = new FileReader("src/avaliacoes/avaliacao02/questao07/historico-" + numero + ".txt");
            BufferedReader br = new BufferedReader(fr);

            String linha;

            // extração e processamento de linhas do arquivo
            do {
                linha = br.readLine();                          // leitura de enésima linha
                System.out.println(linha);

                if (linha != null) {                            // se final do arquivo não tiver sido alcançado...
                    double saldo = Double.parseDouble(linha);   // obtenção de saldo via conversão da linha lida
                    historicoSaldos.add(saldo);                 // inserção de saldo em lista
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

        if (historicoSaldos.size() <= 1) {      // se lista vazia ou ter apenas saldo inicial...
            return 0;                           // retorno de 0 (zero) por inexistência de rendimentos contabilizados
        }
        else {                                  // caso contrário
            // cálculo e retorno de diferença entre saldo inicial e último saldo insridos na lista
            double saldoInicial = historicoSaldos.get(0);
            double saldoFinal = historicoSaldos.get(historicoSaldos.size() - 1);
            double totalRendimentos = saldoFinal - saldoInicial;
            return totalRendimentos;
        }
    }

    // Retorno de rendimento médio com base em histórico de saldos
    public double getRendimentoMedio() {
        double somaRendimentos = 0;                             // totalizador de rendimentos
        int qtdRendimentos = 0;                                 // quantidade de rendimentos

        try {
            FileReader fr = new FileReader("src/temp/avaliacoes/avaliacao02/questao07/historico-" + numero + ".txt");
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
                        somaRendimentos = somaRendimentos + rendimento;
                        qtdRendimentos++;                       // atualização de quantidade de rendimentos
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

        // retorno de rendimento médio via divisão de totalizador por quantidade de rendimentos
        return somaRendimentos / qtdRendimentos;
    }

    static void main(String[] args) {
        ContaPoupanca cp = new ContaPoupanca(50);
        System.out.println(cp.getRendimentoMedio());
    }

}