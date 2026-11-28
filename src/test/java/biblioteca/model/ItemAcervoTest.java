package biblioteca.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemAcervoTest {

    @Test
    void deveCriarLivroComPrazoDevolucaoCorreto() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899, 256);
        assertEquals("Dom Casmurro", livro.getTitulo());
        assertEquals(14, livro.calcularPrazoDevolucao());
        assertEquals(StatusItem.DISPONIVEL, livro.getStatus());
    }
}