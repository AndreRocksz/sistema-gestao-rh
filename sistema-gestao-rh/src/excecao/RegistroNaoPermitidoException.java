package excecao;

public class RegistroNaoPermitidoException extends RuntimeException {

    public RegistroNaoPermitidoException(String mensagem) {

        super(mensagem);
    }
}
