package dao;

import exceptions.RegistroNaoEncontradoException;
import model.Sistema;

import javax.management.InvalidAttributeValueException;
import java.io.*;

public class ArquivoHelper {
    protected static final String NOME_ARQUIVO = "dados.txt";

    protected static void escreverLinha(String linha) throws IOException {
        try (BufferedWriter arq = new BufferedWriter(new FileWriter(NOME_ARQUIVO, true))) {
            arq.write(linha);
            arq.newLine();
        }
    }

    public static void atualizarLinha(String prefixo, String id, String linhaAlterada) throws IOException {
        String idLinha = prefixo + ";" + id + ";";

        File arqOriginal = new File(NOME_ARQUIVO);
        File arqTemp = new File(NOME_ARQUIVO + ".tmp");

        try (
            BufferedReader originalReader = new BufferedReader(new FileReader(arqOriginal));
            BufferedWriter tempWriter = new BufferedWriter(new FileWriter(arqTemp))
        ) {
            String linha;
            while ((linha = originalReader.readLine()) != null) {
                if (linha.startsWith(idLinha)) {
                    tempWriter.write(linhaAlterada);
                } else {
                    tempWriter.write(linha);
                }
                tempWriter.newLine();
            }
        }

        // Apaga o arquivo original, e renomeia o temporário para tomar seu lugar
        if (!arqOriginal.delete() || !arqTemp.renameTo(arqOriginal)) {
            throw new IOException("Não foi possível atualizar o arquivo de dados.");
        }
    }

    public static void lerArquivo(Sistema sistema) throws IOException, RegistroNaoEncontradoException {
        try (BufferedReader arq = new BufferedReader (new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = arq.readLine()) != null) {
                String[] campos = linha.split(";", -1);
                String prefixoLinha = campos[0];
                switch (prefixoLinha) {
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
                        throw new IllegalArgumentException("Prefixo inválido no arquivo: " + prefixoLinha);
                }
            }
        } catch (FileNotFoundException e) {
            // Primeira execução. Arquivo não existe.
        }
    }
}
