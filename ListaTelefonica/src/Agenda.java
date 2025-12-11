import java.util.ArrayList;
import java.util.Scanner;

    public class Agenda {
        private static final String NOME_ARQUIVO = "agenda.txt";
        private static ArrayList<Contato> contatos = new ArrayList<>();
        public static Scanner sc = new Scanner (System.in);

        public static void carregarDadosDoArquivo() {
            try {
                String conteudo = Arquivo.carregar(NOME_ARQUIVO);
                if (conteudo != null && !conteudo.isEmpty()) {
                    String[] linhas = conteudo.split("\n");
                    for (int i = 0; i < linhas.length; i += 3) {
                        if (i + 2 < linhas.length) {
                            String nome = linhas[i];
                            String telefone = linhas[i + 1];
                            String email = linhas[i + 2];
                            contatos.add(new Contato(nome, telefone, email));
                        }
                    }
                    System.out.println("Dados carregados com sucesso!");
                } else {
                    System.out.println("Arquivo vazio ou não encontrado.");
                }
            } catch (Exception e) {
                System.err.println("Erro ao carregar o arquivo: " + e.getMessage());
            }
        }

        public static void salvarDadosNoArquivo() {
            try {
                StringBuilder conteudo = new StringBuilder();
                for (Contato c : contatos) {
                    conteudo.append(c.toFileString());
                }
                Arquivo.salvar(NOME_ARQUIVO, conteudo.toString(), false);
                System.out.println("Dados salvos com sucesso!");
            } catch (Exception e) {
                System.err.println("Erro ao salvar o arquivo: " + e.getMessage());
            }
        }

        public static void listarContatos() {
            if (contatos.isEmpty()) {
                System.out.println("A agenda está vazia.");
                return;
            }
            System.out.println("Lista de Contatos");
            for (int i = 0; i < contatos.size(); i++) {
                System.out.println((i + 1) + ". " + contatos.get(i));
            }
            System.out.println();
        }

        public static void procurarContato() {
            System.out.print("Digite o nome do contato para procurar: ");
            String nomeProcurado = sc.nextLine();
            boolean encontrado = false;
            for (Contato c : contatos) {
                if (c.getNome().equalsIgnoreCase(nomeProcurado)) {
                    System.out.println("Contato encontrado: " + c);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Contato com o nome '" + nomeProcurado + "' não encontrado.");
            }
        }

        public static void incluirContato() {
            System.out.println("Incluir Novo Contato");

            System.out.print("Digite o nome: ");
            String nome = sc.nextLine();

            System.out.print("Digite o telefone: ");
            String telefone = sc.nextLine();

            System.out.print("Digite o email: ");
            String email = sc.nextLine();

            contatos.add(new Contato(nome, telefone, email));
            System.out.println("Contato adicionado com sucesso!");
        }

        public static void excluirContato() {
            listarContatos();
            if (contatos.isEmpty()) {
                return;
            }
            System.out.print("Digite o número do contato que deseja excluir: ");
            try {
                int indice = sc.nextInt() - 1;
                if (indice >= 0 && indice < contatos.size()) {
                    Contato contatoRemovido = contatos.remove(indice);
                    System.out.println("Contato '" + contatoRemovido.getNome() + "' removido com sucesso!");
                } else {
                    System.out.println("Índice inválido.");
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida. Digite um número.");
                sc.nextLine();
            }
        }
}
