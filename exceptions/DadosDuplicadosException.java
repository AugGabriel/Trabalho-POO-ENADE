package exceptions;

public class DadosDuplicadosException extends Exception {

    public DadosDuplicadosException(String tipo, String campo) {
        super(
            "Já existe um registro do tipo " + tipo + " com esse(a) " + campo + "."
        );
    }
}
