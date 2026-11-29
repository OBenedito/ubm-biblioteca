package biblioteca;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import biblioteca.model.Usuario;
import biblioteca.service.BibliotecaService;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("teste")
class PaginasWebTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private BibliotecaService servico;

    @Test
    void paginaInicialMostraOResumo() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("inicio"))
                .andExpect(model().attribute("tamanhoAcervo", 6))
                .andExpect(content().string(containsString("Situacao do acervo")));
    }

    @Test
    void catalogoListaOsSeisItens() throws Exception {
        mvc.perform(get("/acervo"))
                .andExpect(status().isOk())
                .andExpect(view().name("acervo/lista"))
                .andExpect(model().attribute("itens", hasSize(6)))
                .andExpect(content().string(containsString("Memorias Postumas de Bras Cubas")));
    }

    @Test
    void fichaMostraOsCamposDoLivro() throws Exception {
        mvc.perform(get("/acervo/{titulo}", "Dom Casmurro"))
                .andExpect(status().isOk())
                .andExpect(view().name("acervo/ficha"))
                .andExpect(content().string(containsString("Machado de Assis")));
    }

    @Test
    void tituloInexistenteResponde404() throws Exception {
        mvc.perform(get("/acervo/{titulo}", "Livro Inexistente"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("acervo/nao-encontrado"))
                .andExpect(content().string(containsString("Livro Inexistente")));
    }

    @Test
    void folhaDeEstiloEServida() throws Exception {
        mvc.perform(get("/css/biblioteca.css"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(".cabecalho")));
    }

    @Test
    void usuariosEmOrdemAlfabetica() throws Exception {
        String html = mvc.perform(get("/usuarios"))
                .andExpect(status().isOk())
                .andExpect(view().name("usuarios/lista"))
                .andReturn().getResponse().getContentAsString();
        assertTrue(html.indexOf("Ana Souza") < html.indexOf("Bruno Lima"));
    }

    @Test
    void atrasadosSemItensMostraMensagem() throws Exception {
        mvc.perform(get("/acervo/atrasados").param("data", "2026-10-20"))
                .andExpect(status().isOk())
                .andExpect(view().name("acervo/atrasados"))
                .andExpect(model().attribute("itens", hasSize(0)))
                .andExpect(content().string(containsString("Nenhum item em atraso em 20/10/2026")));
    }

    @Test
    @DirtiesContext
    void atrasadosListaItemVencido() throws Exception {
        Usuario bruno = servico.buscarUsuario("2026102");
        servico.emprestar("Central do Brasil", bruno, LocalDate.of(2026, 10, 16));
        mvc.perform(get("/acervo/atrasados").param("data", "2026-10-20"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("itens", hasSize(1)))
                .andExpect(content().string(containsString("Central do Brasil")));
    }
}