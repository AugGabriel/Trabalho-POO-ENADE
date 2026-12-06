package dao;

import exceptions.RegistroNaoEncontradoException;
import model.Curso;
import model.Sistema;

import javax.management.InvalidAttributeValueException;
import java.io.*;

public class ArquivoHelper {
    protected static final String NOME_ARQUIVO = "dados.txt";

    protected static void escreverLinha(String linha) throws IOException {
        try (BufferedWriter arq = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            arq.write(linha);
            arq.newLine();
        }
    }

    private static void lerLinhas(Sistema sistema) throws IOException, RegistroNaoEncontradoException, InvalidAttributeValueException {
        try (BufferedReader arq = new BufferedReader (new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = arq.readLine()) != null) {
                String[] campos = linha.split(";");
                switch (campos[0]) {
                    case AreaDAO.PREFIXO:
                        AreaDAO.carregar(campos, sistema);
                        break;

                    case CursoDAO.PREFIXO:
                        CursoDAO.carregar(campos, sistema);
                        break;

                    case AlunoDAO.PREFIXO:
                        AlunoDAO.carregar(campos, sistema);
                        break;

                    default:
                        // TODO: throw exception
                        break;
                }
            }
        }
    }
}
