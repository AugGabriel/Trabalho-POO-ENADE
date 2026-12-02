package exceptions;

public class EntradaInvalidaException extends Exception {

    public EntradaInvalidaException() {
        super("Entrada inválida.");
    }

    public EntradaInvalidaException(String mensagem) {
        super(mensagem);
    }
}