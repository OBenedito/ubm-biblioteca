package biblioteca.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class ItemAcervoTest {

    private final Usuario ana = new Usuario("Ana Souza", "2026101");

    @Test
    void cadaTipoTemOSeuPrazo() {
        ItemAcervo livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        ItemAcervo revista = new Revista("Revista UBM Ciencia", 2026, 12, "Semestral");
        ItemAcervo midia = new Midia("Central do Brasil", 1998, "DVD", 113);
        ItemAcervo jornal = new Jornal("Jornal de Barra Mansa", LocalDate.of(2026, 8, 28), "Cidades");

        assertEquals(14, livro.calcularPrazoDevolucao());
        assertEquals(7, revista.calcularPrazoDevolucao());
        assertEquals(3, midia.calcularPrazoDevolucao());
        assertEquals(1, jornal.calcularPrazoDevolucao());
    }

    @Test
    void emprestarCalculaADataDeDevolucao() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        livro.emprestar(ana, LocalDate.of(2026, 10, 16));
        assertEquals(StatusItem.EMPRESTADO, livro.getStatus());
        assertEquals(LocalDate.of(2026, 10, 30), livro.getDataDevolucaoPrevista());
    }

    @Test
    void prazoAtravessaAViradaDoMes() {
        Midia midia = new Midia("Central do Brasil", 1998, "DVD", 113);
        midia.emprestar(ana, LocalDate.of(2026, 10, 30));
        assertEquals(LocalDate.of(2026, 11, 2), midia.getDataDevolucaoPrevista());
    }

    @Test
    void atrasoSoComecaDepoisDoPrazo() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        livro.emprestar(ana, LocalDate.of(2026, 10, 16));
        assertEquals(0, livro.diasDeAtraso(LocalDate.of(2026, 10, 30)));
        assertEquals(4, livro.diasDeAtraso(LocalDate.of(2026, 11, 3)));
    }

    @Test
    void restaurarSituacaoRecusaEmprestadoSemData() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> livro.restaurarSituacao(StatusItem.EMPRESTADO, null));
        assertEquals("Item emprestado sem data de devolucao: Dom Casmurro", erro.getMessage());
    }
}