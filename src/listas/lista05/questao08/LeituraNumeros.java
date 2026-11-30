package listas.lista05.questao08;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LeituraNumeros {

    public static final String ARQ_NUMEROS = "src/listas/lista05/questao08/numeros.txt";

    public static void main(String[] args) {
        try {
            int menorNegativo = 0;                        // menor número negativo lido
            int maiorPositivo = 0;                        // maior número positivo lido

            // fluxo de leitura de arquivo indicado por nome e/ou caminho
            FileReader fr = new FileReader(ARQ_NUMEROS);
            // buffer de leitura a partir de fluxo de leitura de arquivo
            BufferedReader br = new BufferedReader(fr);

            String linha = null;

            // leitura de linhas do arquivo
            do {
                linha = br.readLine();                  // leitura de próxima linha

                if (linha != null) {                    // caso seja obtida linha...
                    int n = Integer.parseInt(linha);    // obtenção de inteiro a partir de conversão de linha

                    // atualização de menor negativo se número lido for menor que atual menor negativo
                    if (n < menorNegativo) { menorNegativo = n; }

                    // atualização de maior positivo se número lido for maior que atual maior positivo
                    if (n > maiorPositivo) { maiorPositivo = n; }
                }
            } while (linha != null);

            // listagem de menor negativo ou, ao invés disso, indicação de inexistência de negativos
            if (menorNegativo != 0) {
                System.out.println("Menor número negativo lido: " + menorNegativo);
            }
            else {
                System.out.println("Não há números negativos em arquivo lido!");
            }

            // listagem de maior positivo ou, ao invés disso, indicação de inexistência de positivos
            if (menorNegativo != 0) {
                System.out.println("Maior número positivo lido: " + maiorPositivo);
            }
            else {
                System.out.println("Não há números positivos em arquivo lido!");
            }

            // fechamento de fluxos
            br.close();
            fr.close();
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