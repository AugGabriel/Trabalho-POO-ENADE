package dao;

import model.Area;

import java.io.IOException;

public class AreaDAO {
    public static void salvar(Area area) throws IOException {
        String linha = "AREA;" + area.getCodigo() + ";" + area.getNome();
        ArquivoHelper.escreverLinha(linha);
    }
}
