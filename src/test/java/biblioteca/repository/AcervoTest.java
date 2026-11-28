package biblioteca.repository;

import biblioteca.model.Acervo;
import biblioteca.model.Livro;
import biblioteca.model.StatusItem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AcervoTest {

    @Test
    void deveAdicionarEBuscarItemPorTitulo() throws Exception {
        Acervo acervo = new Acervo();
        Livro livro = new Livro("O Cortico", "Aluisio Azevedo", 1890, 200);
        acervo.adicionar(livro);

        assertEquals(1, acervo.tamanho());
        assertEquals(StatusItem.DISPONIVEL, acervo.buscarPorTitulo("O Cortico").getStatus());
    }
}