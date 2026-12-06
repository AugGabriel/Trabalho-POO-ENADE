package model;

import java.lang.Comparable;

public abstract class Aluno implements Comparable<Aluno> {

    private String nome, matricula;
    private boolean questionarioRespondido;

    protected Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.questionarioRespondido = false;
    }

    protected Aluno(String nome, String matricula, boolean questionarioRespondido) {
        this.nome = nome;
        this.matricula = matricula;
        this.questionarioRespondido = questionarioRespondido;
    }

    public String getNome() {
        return nome;
    }

    public String getNome() { return nome; }
    public String getMatricula() { return this.matricula; }
    public boolean getQuestionarioRespondido() { return this.questionarioRespondido; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return this.getNome() + " (" + this.getMatricula() + ")" + " - " + this.getTipo();
    };

    @Override
    public int compareTo(Aluno aluno) {
        if (this.nome.compareTo(aluno.nome) != 0) {
            return this.nome.compareTo(aluno.nome);
        }

        return this.matricula.compareTo(aluno.matricula);
    }

    public boolean regular() {
        return this.questionarioRespondido;
    }

    public void cadastrarResposta() {
        this.questionarioRespondido = true;
    }
}
