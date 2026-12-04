package model;

public interface Aluno {

    public boolean regular();
    
    public void cadastrarResposta();

    public boolean getQuestionarioRespondido();

    public String getMatricula();
}
