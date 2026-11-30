package listas.lista05.questao09;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class LeituraNumeros {

    public static final String ARQ_NUMEROS   = "src/listas/lista05/questao09/numeros.txt";
    public static final String ARQ_POSITIVOS = "src/listas/lista05/questao09/positivos.txt";

    public static void main(String[] args) {
        try {
            int menorNegativo = 0;                                  // menor número negativo lido
            int maiorPositivo = 0;                                  // maior número positivo lido
            int somaPostivos  = 0;                                  // totalizador (soma) de positivos lidos
            ArrayList<Integer> listaPostivos = new ArrayList<>();   // lista, inicialmente vazia, de positivos lidos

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

                    if (n > 0) {                        // se número lido for positivo...
                        // atualização de maior positivo se número lido for maior que atual maior positivo
                        if (n > maiorPositivo) { maiorPositivo = n; }

                        // atualização de totalizador (soma) e quantidade de positivos
                        somaPostivos = somaPostivos + n;

                        listaPostivos.add(n);           // inserção de positivo em lista
                    }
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

            if (listaPostivos.size() > 0) {             // se lista de positivos não estiver vazia...
                // obtenção de média de números positivos
                double media = (double)somaPostivos / listaPostivos.size();

                System.out.println("Média de números positivos lidos: " + media);

                // fluxo de escrita de arquivo indicado por nome e/ou caminho
                PrintWriter pw = new PrintWriter(ARQ_POSITIVOS);

                // iteração entre positivos inseridos na lista
                for (int i = 0; i < listaPostivos.size(); i++) {
                    int n = listaPostivos.get(i);       // obtenção de enésimo positivo

                    // escrita, em arquivo, de enésimo positivo se ele for igual ou superior à média
                    if (n >= media) { pw.println(n); }
                }

                // fechamento de fluxo de escrita
                pw.close();
            }

            // fechamento de fluxos usados para leitura de arquivo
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