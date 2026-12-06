package model;

public class Concluinte extends Aluno {
    public static final String TIPO_STRING = "CONCLUINTE";
    private boolean presente;
    private double notaFormacaoGeral, notaComponenteEspecifico;

    public Concluinte(String nome, String matricula) {
        super(nome, matricula);
        this.presente = false;
    }

    public Concluinte(String nome, String matricula, boolean questionarioRespondido, boolean presente, Double notaFormacaoGeral, Double notaComponenteEspecifico) {
        super(nome, matricula, questionarioRespondido);
        this.presente = presente;
        this.notaFormacaoGeral = notaFormacaoGeral;
        this.notaComponenteEspecifico = notaComponenteEspecifico;
    }

    public boolean getPresente() { return this.presente; }

    public double getNotaFormacaoGeral() {
        return notaFormacaoGeral;
    }

    public double getNotaComponenteEspecifico() {
        return notaComponenteEspecifico;
    }

    public String getTipo() {
        return TIPO_STRING;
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
        return this.getQuestionarioRespondido() && this.presente;
    }
}
