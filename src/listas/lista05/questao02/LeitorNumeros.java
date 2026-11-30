package listas.lista05.questao02;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class LeitorNumeros {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome e/ou Caminho de Arquivo: ");
        String nomeArquivo = scanner.nextLine();	// entrada de nome e/ou caminho de arquivo
        System.out.print("Quantidade de Números a Ler.: ");
        int limiteNum = scanner.nextInt();			// entrada de limite de números a serem lidos

        double soma = 0;							// soma de números lidos
        int     qtd = 0;							// quantidade de números lidos

        try {
            // fluxo de leitura de arquivo indicado por nome e/ou caminho
            FileReader fr = new FileReader(nomeArquivo);
            // buffer de leitura a partir de fluxo de leitura de arquivo
            BufferedReader br = new BufferedReader(fr);

            String linha;

            // leitura de linhas do arquivo
            do {
                // encerramento de leitura de linhas se quantidade de números lidos for alcançada
                if (qtd == limiteNum) {
                    break;
                }

                linha = br.readLine();                  // leitura de próxima linha

                if (linha != null) {
                    soma += Integer.parseInt(linha);    // obtenção de inteiro a partir de conversão de linha
                    qtd++;                              // incremento de quantidade de números
                }
            } while (linha != null);

            // se números lidos for inferior ao limite de números a serem lidos...
            if (qtd < limiteNum) {
                System.out.println("Leitura de números em quantidade insuficiente!");
            }
            else {                                      // caso contrário...
                double media = soma / qtd;	            // média de números lidos

                // listagem de média de números lidos
                System.out.println("Média de Números: " + media);
            }

            // fechamento de fluxos
            br.close();
            fr.close();
            scanner.close();
        }
        // captura de exceção por inexistência ou inacessibilidade de arquivo indicado por caminho
        catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado ou inacessível!");
        }
        // captura de demais exceções de entrada/saída
        catch (IOException e) {
            System.out.println("Falha em operação de entrada/saída!");
        }
    }

}