package biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.ui.ExtendedModelMap;
import biblioteca.model.Acervo;
import biblioteca.model.ItemIndisponivelException;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.model.Usuario;
import biblioteca.service.BibliotecaService;
import biblioteca.service.EstatisticasService;
import biblioteca.web.InicioController;

@SpringBootTest
@ActiveProfiles("teste")
class MontagemSpringTest {

    @Autowired
    private ApplicationContext contexto;

    @Autowired
    private BibliotecaService servico;

    @Test
    void conteinerMontouServicoComOsDadosIniciais() {
        assertEquals(6, servico.tamanhoAcervo());
        assertEquals(2, servico.quantidadeUsuarios());
    }

    @Test
    void cadaBeanExisteUmaUnicaVez() {
        assertSame(servico, contexto.getBean(BibliotecaService.class));
        assertSame(contexto.getBean(Acervo.class), contexto.getBean(Acervo.class));
    }

    @Test
    void perfilTesteTrocaOsArquivos() {
        assertEquals("acervo-teste.csv", servico.getNomeArquivoAcervo());
        assertEquals("usuarios-teste.csv", servico.getNomeArquivoUsuarios());
    }

    @Test
    void menuNaoRodaNoPerfilTeste() {
        assertTrue(contexto.containsBean("menuBiblioteca"));
        assertFalse(contexto.containsBean("iniciarMenu"));
    }

    @Test
    void paginaInicialMostraAcervo() {
        ExtendedModelMap modelo = new ExtendedModelMap();
        String visao = contexto.getBean(InicioController.class).inicio(modelo);
        assertEquals("inicio", visao);
        assertEquals(6, modelo.getAttribute("tamanhoAcervo"));
        assertEquals(100, modelo.getAttribute("percentualDisponivel"));
    }

    @Test
    @DirtiesContext
    void estatisticasEnxergaMesmoServico()
            throws ItemNaoEncontradoException, ItemIndisponivelException {
        EstatisticasService estatisticas = contexto.getBean(EstatisticasService.class);
        Usuario ana = new Usuario("Ana Souza", "2026101");

        servico.emprestar("Dom Casmurro", ana, LocalDate.of(2026, 10, 16));

        assertEquals(1, estatisticas.quantidadeEmprestados());
    }
}