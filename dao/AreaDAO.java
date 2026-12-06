package dao;

import model.Area;
import model.Sistema;

import java.io.IOException;

public class AreaDAO {
    protected static final String PREFIXO = "AREA";

    public static void salvar(Area area) throws IOException {
        String linha = PREFIXO + ";" + area.getNome() + ";" + area.getCodigo();
        ArquivoHelper.escreverLinha(linha);
    }

    public static void carregar(String[] campos, Sistema sistema) {
        String nome = campos[1],
               codigo = campos[2];
        sistema.cadastrarArea(new Area(nome, codigo));
    }
}
