package listas.lista06.questao05;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Programa {

    static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        BufferedReader br = null;
        String caminhoArquivo = "src/temp/listas/lista06/questao05/numeros.txt";

        try {
            br = new BufferedReader(new FileReader(caminhoArquivo));
            String linha;

            while ((linha = br.readLine()) != null) {

                int numero = Integer.parseInt(linha);

                if (numero >= 15) {
                    numeros.add(numero);
                }
            }

            br.close();

            System.out.println(numeros);
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao abrir arquivo para leitura!");
        } catch (IOException e) {
            System.out.println("Erro ao realizar operação de leitura em arquivo!");
        }
    }

}
