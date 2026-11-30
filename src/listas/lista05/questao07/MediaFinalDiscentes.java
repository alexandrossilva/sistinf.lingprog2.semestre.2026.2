package listas.lista05.questao07;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MediaFinalDiscentes {

    public static final String ARQ_DISCENTES = "src/listas/lista05/questao07/discentes.txt";

    public static void main(String[] args) {
        // instanciação de listas, inicializamente vazias, de nomes de discentes e respectivas notas
        List<String> discentes 	 	= new ArrayList<String>();
        List<Double> mediasFinais	= new ArrayList<Double>();

        try {
            // fluxo de arquivo de nomes de discentes e com caminho indicado por constante estática
            FileReader fr = new FileReader(ARQ_DISCENTES);
            // fluxo secundário com base em fluxo de arquivo anterior
            Scanner sc = new Scanner(fr);

            // leitura de nomes enquanto não se alcançar final de arquivo
            while (sc.hasNext())
                discentes.add(sc.nextLine());		// leitura e inclusão em lista

            // fechamento de fluxos usados para leitura de nomes
            sc.close();
            fr.close();

            // fluxo de entrada padrão (a partir de console)
            Scanner scanner = new Scanner(System.in);

            // entrada de médias finais de discentes
            for (String discente: discentes) {
                System.out.print("Média Final de " + discente.toUpperCase() + ": ");
                mediasFinais.add(scanner.nextDouble());
            }

            // totalização de médias finais
            double somaMediasFinais = 0;
            for (double mediaFinal: mediasFinais) {
                somaMediasFinais = somaMediasFinais + mediaFinal;
            }

            // cálculo de média final geral
            double mediaFinalGeral = somaMediasFinais / mediasFinais.size();

            // listagem de média final geral
            System.out.println("\nMédia Final Geral: " + mediaFinalGeral);

            // fechamento de fluxo de entrada padrão
            scanner.close();
        }
        // captura de exceção por inexistência ou inacessibilidade de arquivo indicado por caminho
        catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado ou inacessível!");
        }
        // captura de demais exceções de entrada/saída
        catch (IOException e) {
            System.out.println("Falha em operação de entrada!");
        }
    }

}