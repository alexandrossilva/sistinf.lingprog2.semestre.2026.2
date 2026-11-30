package listas.lista06.questao02;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Programa {

    static void main(String[] args) {
        BufferedReader br = null;
        int soma = 0;
        String caminhoArquivo = "src/temp/listas/lista06/questao02/numeros.txt";
        
        try {
            br = new BufferedReader(new FileReader(caminhoArquivo));
            String linha;

            while ((linha = br.readLine()) != null) {
                int numero = Integer.parseInt(linha);

                if (numero % 10 == 0) {
                    soma += numero;
                } else {
                    soma -= numero;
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
