package dao;

import exceptions.RegistroNaoEncontradoException;
import model.*;

import javax.management.InvalidAttributeValueException;
import java.io.IOException;

public class AlunoDAO {
    protected static final String PREFIXO = "ALUNO";

    public static void salvar(Aluno aluno, Sistema sistema) throws IOException, RegistroNaoEncontradoException {
        String linha =
            PREFIXO + ";" +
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

    public static void carregar(String[] campos, Sistema sistema) throws RegistroNaoEncontradoException, InvalidAttributeValueException {
        String tipo = campos[1],
               matricula = campos[2],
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

            default:
                // TODO: validar se essa exceção é a melhor opção a lançar
                throw new InvalidAttributeValueException();
        }

        sistema.cadastrarAluno(alunoCarregado, sistema.obterCurso(codigoCurso));
    }
}
