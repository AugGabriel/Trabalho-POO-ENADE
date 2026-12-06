package exceptions;

public class RegistroNaoEncontradoException extends Exception {

    public RegistroNaoEncontradoException(
        String tipo, String nomeCampo, String valorCampo
    ) {
        super(
            "Não foi possível encontrar nenhum(a) " + tipo
            + " com " + nomeCampo
            + " de valor " + valorCampo
            + "."
        );
    }
}
