package listas.lista05.questao11;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LeituraContatos {

    public static final String ARQ_CONTATOS = "src/listas/lista05/questao10/contatos.txt";

    public static void main(String[] args) {
        try {
            // fluxo de arquivo com caminho indicado por constante estática
            FileReader fr = new FileReader(ARQ_CONTATOS);
            // buffer de leitura com base em fluxo de arquivo anterior
            BufferedReader br = new BufferedReader(fr);

            int totalSobrenomes = 0;					// totalizador de quantidade de sobrenomes (todos os contatos)
            int qtdContatos = 0;						// totalizador de quantidade de contatos
            int qtdMaximaSobrenomes = 0;				// quantidade máxima de sobrenomes por contato

            // lista, inicialmente vazia, de nomes de contatos
            ArrayList<String> listaNomes = new ArrayList<String>();

            String linha = null;

            // leitura de linhas do arquivo
            do {
                linha = br.readLine();                  // leitura de próxima linha

                if (linha != null) {                    // caso seja obtida linha...
                    // obtenção de campos de registro de contato
                    String[] campos = linha.split("[|]");

                    String nomeCompleto = campos[0];    // obtenção de nome completo

                    listaNomes.add(nomeCompleto);       // inserção de nome completo em lista

                    // obtenção de partes (nome e sobrenomes)
                    String[] partesNomeCompleto = nomeCompleto.split("[ ]");

                    // obtenção de quantidade de sobrenomes desconsiderando-se primeira parte (nome)
                    int qtdSobrenomes = partesNomeCompleto.length - 1;

                    // atualização de totalizador de quantidade de sobrenomes
                    totalSobrenomes = totalSobrenomes + qtdSobrenomes;

                    // atualização de quantidade máxima de sobrenomes por contato (se for o caso)
                    if (qtdContatos == 1 || qtdSobrenomes > qtdMaximaSobrenomes) {
                        qtdMaximaSobrenomes = qtdSobrenomes;
                    }

                    qtdContatos++;                      // atualização de quantidade de contatos

                    // listagem de quantidade de sobrenomes
                    System.out.println("O contato " + nomeCompleto.toUpperCase() + " possui " + qtdSobrenomes + " sobrenome(s)");
                }
            } while (linha != null);

            // listagem de média de sobrenomes (se houver um ou mais contatos)
            if (qtdContatos > 0) {
                double mediaSobrenomes = totalSobrenomes / (double)qtdContatos;

                System.out.println("\nMédia de sobrenomes por contato: " + mediaSobrenomes);
                System.out.println("\nContato(s) com mais sobrenomes:");

                // iteração entre nomes compeltos de contatos
                for (int i = 0; i < listaNomes.size(); i++) {
                    // obtenção de enésimo nome completo
                    String nomeCompleto = listaNomes.get(i);

                    // obtenção de partes (nome e sobrenomes)
                    String[] partesNomeCompleto = nomeCompleto.split("[ ]");

                    // obtenção de quantidade de sobrenomes desconsiderando-se primeira parte (nome)
                    int qtdSobrenomes = partesNomeCompleto.length - 1;

                    // se quantidade de sobrenomes for idêntica à quantidade máxima de sobrenomes por contato...
                    if (qtdSobrenomes == qtdMaximaSobrenomes) {
                        System.out.println(nomeCompleto.toUpperCase());
                    }
                }
            }

            // fechamento de fluxos usados para leitura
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