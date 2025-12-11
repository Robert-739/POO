import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Cadastro {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a matricula: ");
        int matricula = teclado.nextInt();

        System.out.println("Digite o nome: ");
        String nome = teclado.next();

        System.out.println("Digite o salario: ");
        float salario = teclado.nextFloat();

        System.out.println("Digite o curso: ");
        String curso = teclado.next();

        Professores prof1 = new Professores(matricula, nome, salario,curso);


        System.out.println("Matricula: " + prof1.getCurso());
        System.out.println("Nome: " + prof1.getNome());
        System.out.println("Salario: " + prof1.getSalario());
        System.out.println("Curso: " + prof1.getCurso());
    }
}