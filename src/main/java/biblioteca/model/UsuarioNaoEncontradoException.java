package biblioteca.model;

public class UsuarioNaoEncontradoException extends Exception {

    private static final long serialVersionUID = 1L;

    public UsuarioNaoEncontradoException(String matricula) {
        super("Usuario nao encontrado: matricula " + matricula);
    }
}