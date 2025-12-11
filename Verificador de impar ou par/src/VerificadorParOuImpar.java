public class VerificadorParOuImpar {
    String Verificador(double numero){
    try {
        if (numero % 2 == 0) {
            return "Par";
        } else {
            return "Impar";
        }
    }
    catch (ArithmeticException e){
        return "Numero deve ser inteiro";
    }
    }
}
