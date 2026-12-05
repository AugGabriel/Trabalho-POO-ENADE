package exceptions;

public class RegistroDuplicadoException extends Exception {
    
    public RegistroDuplicadoException(String tipoRegistro, String nomeAtributo) {
        super(
            "Já existe um registro do tipo " + tipoRegistro 
            + " com esse valor de " + nomeAtributo + " cadastrado."
        );
    }
}
