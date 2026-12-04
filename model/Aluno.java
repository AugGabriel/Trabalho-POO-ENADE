package model;

public abstract class Aluno {

    private String nome, matricula;
    private boolean questionarioRespondido;

    protected Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.questionarioRespondido = false;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() { return this.matricula; }

    public boolean getQuestionarioRespondido() { return this.questionarioRespondido; }

    public abstract String getTipo();

    public String toString() {
        return this.getNome() + " (" + this.getMatricula() + ")" + " - " + this.getTipo();
    };

    public boolean regular() {
        return this.questionarioRespondido;
    }

    public void cadastrarResposta() {
        this.questionarioRespondido = true;
    }
}
