package avaliacoes.avaliacao02.questao03;

import java.io.FileWriter;
import java.util.Random;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CriacaoHistoricoContas {

    public static void main(String[] args) {
        Random rd = new Random();

        for (int i = 0; i < 5; i++) {
            int numNovaConta = rd.nextInt(100) + 1;
            ContaPoupanca cp = new ContaPoupanca(numNovaConta);
            cp.depositar(rd.nextInt(100));
            gravarSaldoInicial(cp);
        }
    }

    public static void gravarSaldoInicial(ContaPoupanca cp) {
        try {
            int numConta = cp.getNumero();
            FileWriter fw = new FileWriter("src/avaliacoes/avaliacao02/questao03/historico-" + numConta + ".txt", false);
            PrintWriter pw = new PrintWriter(fw);

            pw.println(cp.getSaldo());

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