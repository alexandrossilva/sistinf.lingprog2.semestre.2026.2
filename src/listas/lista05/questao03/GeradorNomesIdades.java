package listas.lista05.questao03;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class GeradorNomesIdades {

    // constantes usadas para definição de caminhos de arquivos que contém nomes e sobrenomes
    public static final String ARQ_NOMES = "src/listas/lista05/questao03/nomes.txt";
    public static final String ARQ_SOBRENOMES = "src/listas/lista05/questao03/sobrenomes.txt";

    // extração e retorno de lista de linhas lidas a partir de arquivo
    public static ArrayList<String> getLinhas(String caminhoArquivo) {
        // lista para armazenamento de linhas lidas a partir de arquivo
        ArrayList<String> lista = new ArrayList<String>();

        try {
            // leitura de nomes a partir de arquivo de texto
            FileReader fr = new FileReader(caminhoArquivo);
            BufferedReader br = new BufferedReader(fr);

            String linha;

            // leitura de nomes enquanto não se alcançar final de arquivo
            while ((linha = br.readLine()) != null) {
                lista.add(linha);        // leitura e inclusão em lista
            }

            // fechamento de fluxos usados para leitura de nomes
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

        return lista;                   // retorno de lista
    }

    public static void main(String[] args) {
        // obtenção de listas de nomes e sobrenomes usando método declarado anteriormente
        List<String> nomes 	 	= getLinhas(ARQ_NOMES);
        List<String> sobrenomes = getLinhas(ARQ_SOBRENOMES);

        // fluxo de entrada padrão (a partir de console)
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe a quantidade de pessoas: ");
        int n = scanner.nextInt();				// entrada da quantidade de pessoas

        Random gerador = new Random();          // gerador de números

        // geração aleatória de nomes completos e idades de pessoas
        for (int i = 0; i < n; i++) {
            // índice aleatório entre 0 (zero) e quantidade de nomes extraídos
            int indiceNome = gerador.nextInt(nomes.size());
            // índice aleatório entre 0 (zero) e quantidade de sobrenomes extraídos
            int indiceSobrenome = gerador.nextInt(sobrenomes.size());

            // obtenção de nome e sobrenome de listas com base em índices aleatórios gerados
            String nome = nomes.get(indiceNome);
            String sobrenome = sobrenomes.get(indiceSobrenome);

            // idade a partir de número aleatório entre 0 (zero) e 100 (cem)
            int idade = gerador.nextInt(100);

            // listagem de enésima pessoa com base em nome, sobrenome e idades obtidas
            System.out.println(nome + " " + sobrenome + ", " + idade + " ano(s)");
        }

        // fechamento de fluxo de entrada padrão
        scanner.close();
    }

}