import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Entre com um número inteiro: ");
        String n=scanner.nextLine();

        try{
            int numero = Integer.parseInt(n);

            switch (numero % 2) {
                case 0:
                    System.out.println("Número " + numero + ": par");
                    break;
                case 1:
                    System.out.println("Número " + numero + ": impar");
                    break;
            }
        }
        catch(NumberFormatException e){
            System.out.println("Número deve ser inteiro!");
        }
        finally{
            scanner.close();
        }
    }
}