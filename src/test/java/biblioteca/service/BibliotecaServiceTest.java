package biblioteca.service;

import biblioteca.model.Acervo;
import biblioteca.model.Livro;
import biblioteca.model.Usuario;
import biblioteca.repository.RepositorioAcervo;
import biblioteca.repository.RepositorioUsuarios;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class BibliotecaServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void deveListarItensDoAcervo() {
        Acervo acervo = new Acervo();
        acervo.adicionar(new Livro("Dom Casmurro", "Machado de Assis", 1899, 256));
        Map<String, Usuario> usuarios = new HashMap<>();
        RepositorioAcervo repoAcervo = new RepositorioAcervo(tempDir.resolve("acervo.csv"));
        RepositorioUsuarios repoUsuarios = new RepositorioUsuarios(tempDir.resolve("usuarios.csv"));

        BibliotecaService service = new BibliotecaService(acervo, usuarios, repoAcervo, repoUsuarios);

        assertEquals(1, service.listarItens().size());
    }
}