package dao;

import exceptions.RegistroNaoEncontradoException;
import model.Curso;
import model.Sistema;

import java.io.IOException;

public class CursoDAO {
    public static void salvar(Curso curso, Sistema sistema) throws IOException, RegistroNaoEncontradoException {
        String linha = "CURSO;" +
            curso.getCodigo() + ";" +
            curso.getNome() + ";" +
            sistema.obterAreaPorCurso(curso).getCodigo();
        ArquivoHelper.escreverLinha(linha);
    }
}
