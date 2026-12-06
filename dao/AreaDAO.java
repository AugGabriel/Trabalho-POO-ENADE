package dao;

import model.Area;
import model.Sistema;

import java.io.IOException;

public class AreaDAO {
    protected static final String PREFIXO = "AREA";

    public static void salvar(Area area) throws IOException {
        String linha = PREFIXO + ";" + area.getCodigo() + ";" + area.getNome();
        ArquivoHelper.escreverLinha(linha);
    }

    public static void carregar(String[] campos, Sistema sistema) {
        String codigo = campos[1],
               nome = campos[2];
        sistema.cadastrarArea(new Area(nome, codigo));
    }
}
