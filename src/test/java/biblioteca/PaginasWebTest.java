package biblioteca;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("teste")
class PaginasWebTest {

    @Autowired
    private MockMvc mvc;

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
}