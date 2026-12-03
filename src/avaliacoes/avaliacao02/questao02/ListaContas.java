package avaliacoes.avaliacao02.questao02;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ListaContas {

    static void main(String[] args) {
        ArrayList<ContaPoupanca> listaContas = new ArrayList<>();

        try {
            FileReader fr = new FileReader("src/avaliacoes/avaliacao02/questao02/numeros.txt");
            BufferedReader br = new BufferedReader(fr);

            String linha = null;

            do {
                linha = br.readLine();

                if (linha != null) {
                    int numero = Integer.parseInt(linha);
                    ContaPoupanca novaConta = new ContaPoupanca(numero);
                    listaContas.add(novaConta);
                }
            } while (linha != null);

            br.close();
            fr.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Erro ao abrir arquivo para leitura!");
        }
        catch (IOException e) {
            System.out.println("Erro ao realizar operação de leitura em arquivo!");
        }

        System.out.println(listaContas.size());
    }

}
