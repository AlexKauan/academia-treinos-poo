package academia.exception;

public abstract class AcademiaException extends RuntimeException {

    protected AcademiaException(String mensagem) {
        super(mensagem);
    }

    protected AcademiaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
