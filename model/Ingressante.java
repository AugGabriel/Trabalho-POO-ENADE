package model;

public class Ingressante extends Aluno {
    public static final String TIPO_STRING = "INGRESSANTE";
    private int semestreIngresso;

    public Ingressante(String nome, String matricula, int semestreIngresso) {
        super(nome, matricula);
        this.semestreIngresso = semestreIngresso;
    }

    public Ingressante(String nome, String matricula, boolean questionarioRespondido, int semestreIngresso) {
        super(nome, matricula, questionarioRespondido);
        this.semestreIngresso = semestreIngresso;
    }

    public int getSemestreIngresso() { return this.semestreIngresso; }

    public String getTipo() {
        return TIPO_STRING;
    }
}
