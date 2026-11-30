package listas.lista06.questao04;

import java.io.*;

public class Programa {

    static void main(String[] args) {
        BufferedReader br = null;
        String caminhoPasta = "src/temp/listas/lista06/questao04/";

        try {
            br = new BufferedReader(new FileReader(caminhoPasta + "valores.txt"));
            PrintWriter pw = new PrintWriter(caminhoPasta + "resultado.txt");

            String linha;
            int soma = 0;

            while ((linha = br.readLine()) != null) {
                int valor = Integer.parseInt(linha);

                if (valor % 4 == 0) {
                    pw.println(valor * 2);
                } else {
                    soma += valor;
                }
            }

            pw.println("Soma: " + soma);

            br.close();
            pw.close();

            br = new BufferedReader(new FileReader(caminhoPasta + "resultado.txt"));

            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }

            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao abrir arquivo para leitura/escrita!");
        } catch (IOException e) {
            System.out.println("Erro ao realizar operação de leitura/escrita em arquivo!");
        }
    }

}