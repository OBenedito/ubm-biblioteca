package biblioteca.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import biblioteca.model.Acervo;
import biblioteca.model.ItemAcervo;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.model.Livro;
import biblioteca.model.Midia;
import biblioteca.model.StatusItem;
import biblioteca.model.Usuario;

class RepositorioAcervoTest {

    @TempDir
    Path pasta;

    @Test
    void salvarECarregarDevolveOMesmoAcervo() throws IOException, ItemNaoEncontradoException {
        Path arquivo = pasta.resolve("acervo.csv");
        RepositorioAcervo repo = new RepositorioAcervo(arquivo);

        Acervo acervo = new Acervo();
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899, 256);
        Midia midia = new Midia("Central do Brasil", 1998, "DVD", 113);
        acervo.adicionar(livro);
        acervo.adicionar(midia);

        Usuario ana = new Usuario("Ana Souza", "2026101");
        LocalDate dataEmprestimo = LocalDate.of(2026, 10, 16);
        livro.emprestar(ana, dataEmprestimo);

        repo.salvar(acervo);
        Acervo carregado = repo.carregar();

        assertEquals(2, carregado.tamanho());
        ItemAcervo livroCarregado = carregado.buscarPorTitulo("Dom Casmurro");
        assertEquals(StatusItem.EMPRESTADO, livroCarregado.getStatus());
        assertEquals(LocalDate.of(2026, 10, 30), livroCarregado.getDataDevolucaoPrevista());
    }

    @Test
    void linhaEmprestadaSemDataEIgnoradaNaCarga() throws IOException {
        Path arquivo = pasta.resolve("acervo.csv");
        RepositorioAcervo repo = new RepositorioAcervo(arquivo);

        Acervo acervo = new Acervo();
        acervo.adicionar(new Livro("Dom Casmurro", "Machado de Assis", 1899, 256));
        repo.salvar(acervo);

        String linhaInvalida = "Livro; Sem Data; 2000; EMPRESTADO;; Autor; 10";
        Files.writeString(arquivo, linhaInvalida + System.lineSeparator(), StandardOpenOption.APPEND);

        Acervo carregado = repo.carregar();
        assertEquals(1, carregado.tamanho());
    }
}