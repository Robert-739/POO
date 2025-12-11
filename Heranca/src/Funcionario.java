class Funcionario {
    private String nome;
    private int cpf;
    private float  salario;

    public Funcionario(int matricula,String nome, float salario) {
        setMatricula(matricula);
        setNome(nome);
        setSalario(salario);
    }

    void setNome(String nome) {
        this.nome = nome;
    }
    void setMatricula(int matricula) {
        this.cpf = matricula;
    }
    void setSalario(float salario) {
        this.salario = salario;
    }
    String getNome() {
        return nome;
    }
    int getMatricula() {
        return cpf;
    }
    float getSalario() {
        return salario;
    }

}
