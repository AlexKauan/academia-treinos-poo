package academia.exception;

public class BancoDadosException extends AcademiaException {

    public BancoDadosException(String mensagem, Throwable causa) {
        super(mensagem + " Detalhe: " + causa.getMessage(), causa);
    }
}
