import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conta conta;
        int opcao;


            System.out.println("Informe o número da conta: ");
            String numeroConta = sc.nextLine();

            System.out.println("Informe o nome do titular: ");
            String nomeTitular = sc.nextLine();


        System.out.println("Haverá um depósito inicial (s/n)? ");
        char resposta = sc.next().charAt(0);

        if (resposta == 's' || resposta == 'S') {
            System.out.println("Informe o valor do depósito inicial: ");
            double depositoInicial = sc.nextDouble();
            conta = new Conta(numeroConta, nomeTitular, depositoInicial);
        } else {
            conta = new Conta(numeroConta, nomeTitular);
        }

        System.out.println("\nConta criada com sucesso!");
        System.out.println(conta);

        do {
            System.out.println("\nMenu de opções");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("0 - sair");
            System.out.println("Escolha a operação");

            opcao = sc.nextInt();


            switch (opcao) {
                case 1:
                    System.out.println("\nRealizando um depósito");
                    System.out.println("Informe o valor a ser depositado: ");
                    double valorDeposito = sc.nextDouble();
                    conta.depositar(valorDeposito);
                    System.out.println(conta);
                    break;

                case 2:
                    System.out.println("\nRealizando um saque");
                    System.out.println("Informe o valor a ser sacado: ");
                    double valorSaque = sc.nextDouble();
                    conta.sacar(valorSaque);
                    System.out.println(conta);
                    break;

                case 0:
                    System.out.println("Finalizando o programa");
                    break;

                default:
                    System.out.println("Opção invalida");
                    break;
            }
        }while(opcao != 0);

        sc.close();
    }
}