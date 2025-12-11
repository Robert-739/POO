import java.util.*;

public class Main {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Agenda.carregarDadosDoArquivo();

    int opcao = 0;

    do {
        System.out.println("\nMenu da Agenda");
        System.out.println("1 - Listar todos os contatos cadastrados");
        System.out.println("2 - Procurar e listar por determinado nome");
        System.out.println("3 - Incluir contato");
        System.out.println("4 - Excluir contato");
        System.out.println("5 - Encerrar programa");
        System.out.print("Escolha uma opção: ");

        try {
            opcao = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            sc.nextLine();
            opcao = 0;
            continue;
        }

        sc.nextLine();

        switch (opcao) {
            case 1:
                Agenda.listarContatos();
                break;
            case 2:
                Agenda.procurarContato();
                break;
            case 3:
                Agenda.incluirContato();
                break;
            case 4:
                Agenda.excluirContato();
                break;
            case 5:
                Agenda.salvarDadosNoArquivo();
                System.out.println("Programa encerrado. Dados salvos.");
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }

    } while (opcao != 5);
    sc.close();
}
}