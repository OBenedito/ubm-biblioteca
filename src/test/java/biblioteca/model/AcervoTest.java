package biblioteca.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AcervoTest {

    private Acervo acervo;

    @BeforeEach
    void criarAcervoComTresItens() {
        acervo = new Acervo();
        acervo.adicionar(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        acervo.adicionar(new Revista("Revista UBM Ciencia", 2026, 12, "Semestral"));
        acervo.adicionar(new Midia("Central do Brasil", 1998, "DVD", 113));
    }

    @Test
    void adicionarAumentaTamanho() {
        acervo.adicionar(new Livro("O Cortico", "Aluisio Azevedo", 1890));
        assertEquals(4, acervo.tamanho());
    }

    @Test
    void cadaTesteRecebeUmAcervoNovo() {
        assertEquals(3, acervo.tamanho());
    }

    @Test
    void adicionarItemRepetidoLancaExcecao() {
        Livro repetido = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        assertThrows(IllegalArgumentException.class, () -> acervo.adicionar(repetido));
        assertEquals(3, acervo.tamanho());
    }

    @Test
    void buscarPorTituloIgnoraMaiusculas() throws ItemNaoEncontradoException {
        ItemAcervo item = acervo.buscarPorTitulo("dom casmurro");
        assertEquals("Dom Casmurro", item.getTitulo());
    }

    @Test
    void buscarTituloInexistenteLancaExcecao() {
        ItemNaoEncontradoException erro = assertThrows(ItemNaoEncontradoException.class,
                () -> acervo.buscarPorTitulo("Iracema"));
        assertEquals("Item nao encontrado: Iracema", erro.getMessage());
    }
}