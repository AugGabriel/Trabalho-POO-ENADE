package exceptions;

public EntradaInvalidaException extends Exception {

    public EntradaInvalidaException() {
        super("Entrada inválida.");
    }

    public EntradaInvalidaException(String mensagem) {
        super(mensagem);
    }
}