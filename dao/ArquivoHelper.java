package dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ArquivoHelper {
    protected static final String NOME_ARQUIVO = "dados.txt";

    protected static void escreverLinha(String linha) throws IOException {
        try (BufferedWriter arq = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            arq.write(linha);
            arq.newLine();
        }
    }
}
