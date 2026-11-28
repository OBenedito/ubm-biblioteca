package biblioteca.model;

public class ItemNaoEncontradoException extends Exception {

    private static final long serialVersionUID = 1L;

    public ItemNaoEncontradoException(String titulo) {
        super("Item nao encontrado: " + titulo);
    }
}