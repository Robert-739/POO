//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Pesagem {
    public static void main(String[] args) {
        Pessoas P1 = new Pessoas("Jose",20,90, 1.85f);
        Pessoas P2 = new Pessoas("Maria", 26,60,1.72f);

        System.out.println("Primeira Pessoa:");
        P1.mostrarNome();
        P1.mostrarIdade();
        P1.mostrarPeso();
        P1.mostrarAltura();
        System.out.printf(P1.calcularIMC());

        System.out.println("\n\nSegunda Pessoa:");
        P2.mostrarNome();
        P2.mostrarIdade();
        P2.mostrarPeso();
        P2.mostrarAltura();
        System.out.printf(P2.calcularIMC());
    }
}