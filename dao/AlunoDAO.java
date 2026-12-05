package dao;

import exceptions.RegistroNaoEncontradoException;
import model.*;

import java.io.IOException;

public class AlunoDAO {
    public static void salvar(Aluno aluno, Sistema sistema) throws IOException, RegistroNaoEncontradoException {
        String linha =
            aluno.getTipo() + ";" +
            aluno.getMatricula() + ";" +
            sistema.obterCursoPorAluno(aluno).getCodigo() + ";" +
            aluno.getNome() + ";" +
            aluno.getQuestionarioRespondido() + ";";
        if (aluno instanceof Ingressante) {
            linha += (Integer.toString( ((Ingressante) aluno).getSemestreIngresso() ));
        }
        else if (aluno instanceof Concluinte) {
            linha +=
                ((Concluinte) aluno).getPresente() + ";" +
                ((Concluinte) aluno).getNotaFormacaoGeral() + ";" +
                ((Concluinte) aluno).getNotaComponenteEspecifico();
        }
        // TODO: else { throw exception }
        ArquivoHelper.escreverLinha(linha);
    }
}
