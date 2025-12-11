public class Conta {
    private final String numeroConta;
    private String nomeTitular;
    private double saldo;

    public Conta(String numeroConta, String nomeTitular, double depositoInicial) {
        this.numeroConta = numeroConta;
        setMudarNome(nomeTitular);
        depositar(depositoInicial);
    }
    public Conta(String numeroConta, String nomeTitular) {
        this(numeroConta, nomeTitular, 0.0);
    }


    public void setMudarNome(String novoNomeT) {
        if(novoNomeT != "null" && !novoNomeT.trim().isEmpty()){
            this.nomeTitular = novoNomeT;
        }
        else{
            System.out.println("O nome deve ser informado!");
        }
    }


    public void depositar(double valor) {
        if(valor >= 0){
            this.saldo += valor;
        }
        else{
            System.out.println("O valor de deposito deve ser positivo!");
        }
    }
    public void sacar(double valor) {
        double taxaSaque = 3.00;
        if(valor > 0){
            if(this.saldo >= valor + taxaSaque){
                this.saldo -= valor+taxaSaque;
            }
            else {
                System.out.println("O valor na conta é insuficiente!");
            }
        }
        else{
            System.out.println("O valor de saque deve ser positivo!");
        }
    }
    public String getNumeroConta() {
        return numeroConta;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public double getSaldo() {
        return saldo;
    }
    public String toString(){
        return "Conta: " + getNumeroConta() + "\nTitular: " + getNomeTitular() + "\nSaldo: " + String.format("%.2f", getSaldo());
    }
}
