public class Pessoas {
    String nome;
    int idade;
    float peso,altura;
    float imc;

    public void mostrarNome (){
        System.out.println("Nome: " + nome);
    }
    public void mostrarIdade (){
        System.out.println("Idade: " + idade);
    }
    public void mostrarPeso (){
        System.out.println("Peso: " + peso);
    }
    public void mostrarAltura (){
        System.out.println("Altura: " + altura);
    }
    public String calcularIMC(){
        imc =  peso/(altura*altura);
        if(imc<18.5){
            return (imc + " - Abaixo do peso ideal!");
        }
        else if(imc>=18.5 && imc<24.9){
            return (String.format("%.2f",imc) + " - Peso normal!");
        }
        else if(imc>=24.9 && imc<29.9){
            return (String.format("%.2f",imc) + " - Acima do peso!");
        }
        else if(imc>=29.9 && imc<34.9){
            return (String.format("%.2f",imc) + " - Obesida grau 1!");
        }
        else if(imc>=34.9 && imc<39.9){
            return (String.format("%.2f",imc) + " - Obesida grau 2!");
        }
        else if(imc>=39.9){
            return (String.format("%.2f",imc) + " - Obesida grau 3!");
        }
        else{
            return ("Valor invalido!");
        }
    }

    public Pessoas(String nome, int idade, float peso, float altura) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }
}
