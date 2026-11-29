package exceptions;

public class RegistroPreRequisitoNaoCadastrado extends Exception {

    public RegistroPreRequisitoNaoCadastrado(String tipoRegistro) {
        super(
            "É necessário cadastrar registros do tipo " + tipoRegistro + " primeiro."
        );
    }
}
