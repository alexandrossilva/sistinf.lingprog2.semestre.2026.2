package listas.lista06.questao01;

import java.io.*;

public class Programa {

    static void main(String[] args) {
        FileWriter fw = null;
        BufferedReader br = null;
        String caminhoArquivo = "src/temp/listas/lista06/questao01/dados.txt";

        try {
            fw = new FileWriter(caminhoArquivo);
            fw.write("XY");
            fw.close();

            fw = new FileWriter(caminhoArquivo, true);
            fw.write("Z");
            fw.close();

            br = new BufferedReader(new FileReader(caminhoArquivo));

            System.out.println(br.readLine());
            br.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Erro ao abrir arquivo para leitura e/ou escrita!");
        }
        catch (IOException e) {
            System.out.println("Erro ao realizar operação de leitura/escrita em arquivo!");
        }
    }

}
