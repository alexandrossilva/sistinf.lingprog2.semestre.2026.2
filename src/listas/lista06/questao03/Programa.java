package listas.lista06.questao03;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Programa {

    static void main(String[] args) {
        BufferedReader br = null;
        String caminhoArquivo = "src/temp/listas/lista06/questao03/numeros.txt";
        int soma = 0;

        try {
            br = new BufferedReader(new FileReader(caminhoArquivo));

            String linha;

            while ((linha = br.readLine()) != null) {

                try {
                    soma += Integer.parseInt(linha);
                } catch (NumberFormatException e) {
                    System.out.println("Inválido");
                }
            }

            System.out.println(soma);

            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao abrir arquivo para leitura!");
        } catch (IOException e) {
            System.out.println("Erro ao realizar operação de leitura em arquivo!");
        }
    }

}