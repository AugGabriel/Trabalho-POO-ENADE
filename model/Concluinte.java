package model;

public class Concluinte implements Aluno {
    
    private String nome, matricula;
    private boolean questionarioRespondido, presente;
    private double notaFormacaoGeral, notaComponenteEspecifico;

    public Concluinte(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.questionarioRespondido = false;
        this.presente = false;
    }

    public boolean getPresente() { return this.presente; }
    public boolean getQuestionarioRespondido() { return this.questionarioRespondido; }
    public String getMatricula() { return this.matricula; }

    public String toString() {
        return this.nome + " (" + this.matricula + ")" + " - CONCLUINTE";
    }

    public void cadastrarProva(double notaFormacaoGeral, double notaComponenteEspecifico) {
        this.notaFormacaoGeral = notaFormacaoGeral;
        this.notaComponenteEspecifico = notaComponenteEspecifico;
        this.presente = true;
    }

    public double calcularNota() {
        return (this.notaFormacaoGeral * 0.3) + (this.notaComponenteEspecifico * 0.7);
    }

    public boolean regular() {
        return this.questionarioRespondido && this.presente;
    }

    public void cadastrarResposta() {
        this.questionarioRespondido = true;
    }
}
