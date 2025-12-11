import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        String input = scanner.nextLine();

        try {
            int numero = Integer.parseInt(input);

            if (numero % 2 == 0) {
                System.out.println("O número " + numero + " é par.");
            } else {
                System.out.println("O número " + numero + " é ímpar.");
            }
        } catch (Exception e) {
            System.out.println("O valor inserido deve ser inteiro");
        }
        finally {
            scanner.close();
        }
    }
}