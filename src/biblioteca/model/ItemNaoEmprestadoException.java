package biblioteca.model;

public class ItemNaoEmprestadoException extends Exception {

    private static final long serialVersionUID = 1L;

    public ItemNaoEmprestadoException(ItemAcervo item) {
        super(item.getTitulo() + " nao esta emprestado ("
                + item.getStatus().getDescricao() + ")");
    }
}