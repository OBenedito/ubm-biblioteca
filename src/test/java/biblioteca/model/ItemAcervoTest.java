package biblioteca.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ItemAcervoTest {

    private Usuario ana;

    @BeforeEach
    void preparar() {
        ana = new Usuario("Ana Souza", "2026101", "Engenharia de Software", "ana@ubm.br");
    }

    @Test
    void emprestarDefineStatusEDevolucaoPrevista() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        LocalDate data = LocalDate.of(2026, 10, 16);

        livro.emprestar(ana, data);

        assertEquals(StatusItem.EMPRESTADO, livro.getStatus());
        assertEquals(data.plusDays(14), livro.getDataDevolucaoPrevista());
        assertFalse(livro.estaDisponivel());
    }

    @Test
    void devolverNoPrazoRetornaZeroELimpaData() {
        Midia midia = new Midia("Central do Brasil", 1998, "DVD", 113);
        LocalDate emprestimo = LocalDate.of(2026, 10, 16);
        livroOuMidiaEmprestar(midia, emprestimo);

        long atraso = midia.devolver(LocalDate.of(2026, 10, 19));

        assertEquals(0, atraso);
        assertEquals(StatusItem.DISPONIVEL, midia.getStatus());
        assertTrue(midia.getDataDevolucaoPrevista() == null);
        assertTrue(midia.estaDisponivel());
    }

    @Test
    void devolverAposPrazoRetornaDiasDeAtraso() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        livro.emprestar(ana, LocalDate.of(2026, 10, 16));

        long atraso = livro.devolver(LocalDate.of(2026, 11, 3));

        assertEquals(4, atraso);
        assertEquals(StatusItem.DISPONIVEL, livro.getStatus());
    }

    @Test
    void registrarExtravioMarcaExtraviadoELimpaData() {
        Jornal jornal = new Jornal("Jornal de Barra Mansa", LocalDate.of(2026, 8, 28), "Cidades");
        jornal.emprestar(ana, LocalDate.of(2026, 10, 16));

        jornal.registrarExtravio();

        assertEquals(StatusItem.EXTRAVIADO, jornal.getStatus());
        assertTrue(jornal.getDataDevolucaoPrevista() == null);
    }

    @Test
    void calcularPrazoDevolucaoPorTipo() {
        assertEquals(14, new Livro("A", "B", 2000).calcularPrazoDevolucao());
        assertEquals(7, new Revista("A", 2000, 1, "Semanal").calcularPrazoDevolucao());
        assertEquals(3, new Midia("A", 2000, "DVD", 90).calcularPrazoDevolucao());
        assertEquals(1, new Jornal("A", LocalDate.of(2026, 1, 1), "Geral").calcularPrazoDevolucao());
    }

    @Test
    void fichaDoLivroTemOsCamposEmOrdem() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Map<String, String> ficha = livro.getFicha();

        assertEquals(List.of("Titulo", "Ano", "Status", "Autor", "Paginas"),
                new ArrayList<>(ficha.keySet()));
        assertEquals("Machado de Assis", ficha.get("Autor"));
    }

    @Test
    void emprestarItemIndisponivelLancaExcecao() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        livro.emprestar(ana, LocalDate.of(2026, 10, 16));

        IllegalStateException erro = assertThrows(IllegalStateException.class,
                () -> livro.emprestar(ana, LocalDate.of(2026, 10, 17)));
        assertEquals("Dom Casmurro: indisponivel (Emprestado)", erro.getMessage());
    }

    private void livroOuMidiaEmprestar(ItemAcervo item, LocalDate data) {
        item.emprestar(ana, data);
    }
}