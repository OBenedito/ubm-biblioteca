package biblioteca.model;

public class ItemIndisponivelException extends Exception {

    private static final long serialVersionUID = 1L;

    public ItemIndisponivelException(ItemAcervo item) {
        super(item.getTitulo() + " esta indisponivel ("
                + item.getStatus().getDescricao() + ")");
    }
}