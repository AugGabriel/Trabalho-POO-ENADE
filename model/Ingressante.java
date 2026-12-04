package model;

public class Ingressante implements Aluno {
    
    private int semestreIngresso;
    private String nome, matricula;
    private boolean questionarioRespondido;

    public Ingressante(String nome, String matricula, int semestreIngresso) {
        this.nome = nome;
        this.matricula = matricula;
        this.questionarioRespondido = false;
        this.semestreIngresso = semestreIngresso;
    }

    public int getSemestreIngresso() { return this.semestreIngresso; }
    public boolean getQuestionarioRespondido() { return this.questionarioRespondido; }
    public String getMatricula() { return this.matricula; }

    public String toString() {
        return this.nome + " (" + this.matricula + ")" + " - INGRESSANTE";
    }

    public boolean regular() {
        return this.questionarioRespondido;
    }

    public void cadastrarResposta() {
        this.questionarioRespondido = true;
    }
}
