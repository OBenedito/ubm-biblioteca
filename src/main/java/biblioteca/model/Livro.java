package biblioteca.model;

import java.util.Map;

public final class Livro extends ItemAcervo {

    private String autor;
    private int numeroPaginas;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
    }

    public Livro(String titulo, String autor, int ano) {
        super(titulo, ano);
        this.autor = autor;
    }

    public Livro(String titulo, String autor, int ano, int paginas) {
        this(titulo, autor, ano);
        this.numeroPaginas = paginas;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 14;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public Map<String, String> getFicha() {
        Map<String, String> ficha = super.getFicha();
        ficha.put("Autor", autor);
        ficha.put("Paginas", String.valueOf(numeroPaginas));
        return ficha;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + autor;
    }

    public String getAutor() {
        return autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
}