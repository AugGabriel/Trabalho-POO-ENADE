package dao;

import exceptions.RegistroNaoEncontradoException;
import model.*;

import java.io.IOException;

public class AlunoDAO {
    protected static final String PREFIXO = "ALUNO";

    private static String getObjString(Aluno aluno, Curso curso) {
        String objString =
            PREFIXO + ";" +
            aluno.getMatricula() + ";" +
            aluno.getTipo() + ";" +
            curso.getCodigo() + ";" +
            aluno.getNome() + ";" +
            aluno.getQuestionarioRespondido() + ";";

        if (aluno instanceof Ingressante) {
            objString += (Integer.toString( ((Ingressante) aluno).getSemestreIngresso() ));
        }

        else if (aluno instanceof Concluinte) {
            objString +=
                ((Concluinte) aluno).getPresente() + ";" +
                ((Concluinte) aluno).getNotaFormacaoGeral() + ";" +
                ((Concluinte) aluno).getNotaComponenteEspecifico();
        }

        else {
            throw new IllegalArgumentException("Tipo de aluno inválido: " + aluno.getClass().getSimpleName());
        }

        return objString;
    }

    public static void salvar(Aluno aluno, Curso curso) throws IOException {
        ArquivoHelper.escreverLinha(getObjString(aluno, curso));
    }

    public static void atualizar(Aluno aluno, Curso curso) throws IOException {
        ArquivoHelper.atualizarLinha(PREFIXO, aluno.getMatricula(), getObjString(aluno, curso));
    }

    public static void carregar(String[] campos, Sistema sistema) throws RegistroNaoEncontradoException {
        String matricula = campos[1],
               tipo = campos[2],
               codigoCurso = campos[3],
               nome = campos[4];
        boolean questionarioRespondido = Boolean.parseBoolean(campos[5]);

        Aluno alunoCarregado;
        switch (tipo) {
            case Ingressante.TIPO_STRING:
                int semestreIngresso = Integer.parseInt(campos[6]);
                alunoCarregado = new Ingressante(nome, matricula, questionarioRespondido, semestreIngresso);
                break;

            case Concluinte.TIPO_STRING:
                boolean presente = Boolean.parseBoolean(campos[6]);
                double notaFormacaoGeral = Double.parseDouble(campos[7]),
                       notaComponenteEspecifico = Double.parseDouble(campos[8]);
                alunoCarregado = new Concluinte(nome, matricula, questionarioRespondido, presente, notaFormacaoGeral, notaComponenteEspecifico);
                break;

            default:
                throw new IllegalArgumentException("Tipo de aluno inválido no arquivo: " + tipo);
        }

        sistema.cadastrarAluno(alunoCarregado, sistema.obterCurso(codigoCurso));
    }
}
