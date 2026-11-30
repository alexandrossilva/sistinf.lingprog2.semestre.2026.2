package listas.lista05.questao12;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ListaContatos {

    public static final String ARQ_CONTATOS = "src/listas/lista05/questao12/contatos.txt";
    public static ArrayList<ContatoTelefonico> listaContatos = null;
    public static Scanner scanner 							 = null;

    public static void lerContatos() {
        try {
            // fluxo de arquivo com caminho indicado por constante estática
            FileReader fr = new FileReader(ARQ_CONTATOS);
            // buffer de leitura com base em fluxo de arquivo anterior
            BufferedReader br = new BufferedReader(fr);

            String linha = null;

            // leitura de linhas do arquivo
            do {
                linha = br.readLine();                  // leitura de próxima linha

                if (linha != null) {                    // caso seja obtida linha...
                    // obtenção, na forma de vetor de strings, de campos de registro de contato
                    String[] campos = linha.split("[|]");

                    String nome = campos[0];
                    String telefone = campos[1];
                    String categoria = campos[2];

                    // instanciação de objeto da classe ContatoTelefonico a partir de campos do registro de contato
                    ContatoTelefonico contato = new ContatoTelefonico(nome, telefone, categoria);

                    listaContatos.add(contato);         // inserção de objeto em lista
                }
            } while (linha != null);

            System.out.printf("Contatos recuperados de arquivo: %d\n\n", listaContatos.size());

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

    public static void gravarContatos() {
        if (listaContatos.isEmpty())
            System.out.println("Não há contatos cadastrados!");
        else {
            try {
                // abertura de fluxo de saída de arquivo (sem sobrepor seu conteúdo anterior)
                PrintWriter pw = new PrintWriter(ARQ_CONTATOS);

                // iteração entre contatos inseridos na lista
                for (int i = 0; i < listaContatos.size(); i++) {
                    // obtenção de enésimo contato
                    ContatoTelefonico contato = listaContatos.get(i);

                    // escrita de dados de contato em arquivo
                    pw.println(contato.getNomeCompleto() + "|" + contato.getTelefone() + "|" + contato.getCategoria());
                }

                System.out.println("Contatos gravados em arquivo: " + listaContatos.size());

                // fechamento de fluxo de escrita
                pw.close();
            }
            // captura de exceção por inexistência ou inacessibilidade de arquivo indicado por caminho
            catch (FileNotFoundException e) {
                System.out.println("Arquivo não encontrado ou inacessível!");
            }
            // captura de demais exceções de entrada/saída
            catch (IOException e) {
                System.out.println("Falha em operação de saída!");
            }
        }
    }

    public static void adicionarContato() {
        System.out.println("INFORME DADOS DE CONTATO A SER ADICIONADO");

        System.out.print("Nome.....: ");
        String nome = scanner.nextLine();

        System.out.print("Telefone.: ");
        String telefone = scanner.nextLine();

        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        ContatoTelefonico contato = new ContatoTelefonico(nome, telefone, categoria);

        listaContatos.add(contato);
    }

    public static void listarContatos() {
        if (listaContatos.isEmpty())
            System.out.println("Não há contatos cadastrados!");
        else {
            int contador = 0;	// contador

            System.out.print("Categoria desejada: ");
            String categoria = scanner.nextLine();

            System.out.println("CONTATOS TELEFÔNICOS (" + categoria.toUpperCase() + ")");

            // iteração entre contatos inseridos em lista
            for (int i = 0; i < listaContatos.size(); i++) {
                // obtenção de enésimo contato telefônico
                ContatoTelefonico contato = listaContatos.get(i);

                // listagem de dados de enésimo contato se categoria corresponder àquela indicada pelo usuário
                if (contato.getCategoria().equalsIgnoreCase(categoria)) {
                    System.out.printf("CONTATO %d\n", ++contador);
                    System.out.printf("Nome.....: %s\n", contato.getNomeCompleto());
                    System.out.printf("Telefone.: %s\n", contato.getTelefone());
                    System.out.printf("Categoria: %s\n\n", contato.getCategoria());
                }
            }

            if (contador == 0) {
                System.out.println("Não há contatos da categoria desejada!\n");
            }
        }
    }

    public static void main(String[] args) {
        scanner 	  = new Scanner(System.in);
        listaContatos = new ArrayList<ContatoTelefonico>();

        lerContatos();

        String op;

        do {
            System.out.printf("Adicionar (A), Listar (L) ou Encerrar (E)? ");
            op = scanner.nextLine().toLowerCase();

            switch(op) {
                case "a": adicionarContato(); break;
                case "l": listarContatos(); break;
            }
        } while (!op.equals("e"));

        gravarContatos();
    }

}