class Professores extends Funcionario {
    private String curso;

    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getCurso() {
        return curso;
    }

    public Professores(int matricula, String nome, float salario, String curso) {
        setCurso(curso);


    }
}
