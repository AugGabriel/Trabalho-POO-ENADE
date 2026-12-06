package dao;

import exceptions.RegistroNaoEncontradoException;
import model.Area;
import model.Curso;
import model.Sistema;

import java.io.IOException;

public class CursoDAO {
    protected static final String PREFIXO = "CURSO";

    public static void salvar(Curso curso, Area area) throws IOException {
        String linha =
            PREFIXO + ";" +
            curso.getCodigo() + ";" +
            curso.getNome() + ";" +
            area.getCodigo();

        ArquivoHelper.escreverLinha(linha);
    }

    public static void carregar(String[] campos, Sistema sistema) throws RegistroNaoEncontradoException {
        String codigo = campos[1],
               nome = campos[2],
               codigoArea = campos[3];
        Curso cursoCarregado = new Curso(codigo, nome);
        sistema.cadastrarCurso(cursoCarregado, sistema.obterAreaPorCodigo(codigoArea));
    }
}
