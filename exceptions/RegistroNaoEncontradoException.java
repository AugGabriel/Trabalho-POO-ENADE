package exceptions;

public class RegistroNaoEncontradoException extends Exception {

    public RegistroNaoEncontradoException(
        String tipo, String nomeCampo, String valorCampo
    ) {
        super(
            "Não foi possível encontrar nenhum registro do tipo " + tipo
            + " com o campo " + nomeCampo
            + " possuindo o valor " + valorCampo
            + "."
        );
    }
}
