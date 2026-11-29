package exceptions;

public class BuscaSemResultadosException extends Exception {

    public BuscaSemResultadosException(
        String tipo, String nomeCampo, String valorCampo
    ) {
        super(
            "Nenhum registro do tipo " + tipo
            + " com o campo " + nomeCampo
            + " possuindo o valor " + valorCampo
            + " foi encontrado."
        );
    }
}
