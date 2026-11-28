package biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;
import biblioteca.model.Acervo;
import biblioteca.service.BibliotecaService;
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
        String pagina = contexto.getBean(InicioController.class).inicio();
        assertTrue(pagina.contains("Acervo: 6 itens, 0 emprestado(s)"));
    }
}