package biblioteca.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import java.util.HashMap;
import org.junit.jupiter.api.Test;
import biblioteca.model.Acervo;
import biblioteca.model.ItemIndisponivelException;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.model.Livro;
import biblioteca.model.Midia;
import biblioteca.model.Usuario;

class EstatisticasServiceTest {

    @Test
    void aposEmprestarAtualizaEmprestadosEPercentualDisponivel()
            throws ItemNaoEncontradoException, ItemIndisponivelException {
        Acervo acervo = new Acervo();
        acervo.adicionar(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        acervo.adicionar(new Livro("O Cortico", "Aluisio Azevedo", 1890));
        acervo.adicionar(new Midia("Central do Brasil", 1998, "DVD", 113));
        acervo.adicionar(new Livro("Memorias Postumas de Bras Cubas", "Machado de Assis", 1881));

        BibliotecaService servico = new BibliotecaService(acervo, new HashMap<>(), null, null);
        EstatisticasService estatisticas = new EstatisticasService(servico);
        Usuario ana = new Usuario("Ana Souza", "2026101");

        servico.emprestar("Dom Casmurro", ana, LocalDate.of(2026, 10, 16));

        assertEquals(1, estatisticas.quantidadeEmprestados());
        assertEquals(75, estatisticas.percentualDisponivel());
    }

    @Test
    void acervoVazioRetornaZeroNoPercentualDisponivel() {
        BibliotecaService servico = new BibliotecaService(new Acervo(), new HashMap<>(), null, null);
        EstatisticasService estatisticas = new EstatisticasService(servico);

        assertEquals(0, estatisticas.quantidadeEmprestados());
        assertEquals(0, estatisticas.percentualDisponivel());
    }
}