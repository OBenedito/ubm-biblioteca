package biblioteca.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import biblioteca.model.Acervo;
import biblioteca.model.ItemAcervo;
import biblioteca.model.ItemIndisponivelException;
import biblioteca.model.ItemNaoEmprestadoException;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.model.Livro;
import biblioteca.model.Midia;
import biblioteca.model.StatusItem;
import biblioteca.model.Usuario;
import biblioteca.model.UsuarioNaoEncontradoException;

class BibliotecaServiceTest {

    private BibliotecaService servico;
    private Usuario ana;

    @BeforeEach
    void montarServico() {
        Acervo acervo = new Acervo();
        acervo.adicionar(new Livro("Dom Casmurro", "Machado de Assis", 1899, 256));
        acervo.adicionar(new Livro("O Cortico", "Aluisio Azevedo", 1890, 304));
        acervo.adicionar(new Midia("Central do Brasil", 1998, "DVD", 113));

        ana = new Usuario("Ana Souza", "2026101", "Engenharia de Software", "ana@ubm.br");
        Usuario bruno = new Usuario("Bruno Lima", "2026102", "Sistemas de Informacao", "bruno@ubm.br");
        Usuario carla = new Usuario("Carla Mendes", "2026103", "Engenharia de Software", "carla@ubm.br");

        Map<String, Usuario> usuarios = new HashMap<>();
        usuarios.put(ana.getMatricula(), ana);
        usuarios.put(bruno.getMatricula(), bruno);
        usuarios.put(carla.getMatricula(), carla);

        servico = new BibliotecaService(acervo, usuarios, null, null);
    }

    @Test
    void deveListarItensDoAcervo() {
        assertEquals(3, servico.listarItens().size());
    }

    @Test
    void emprestarMudaStatusEMarcaADevolucao()
            throws ItemNaoEncontradoException, ItemIndisponivelException {
        servico.emprestar("Dom Casmurro", ana, LocalDate.of(2026, 10, 16));
        ItemAcervo livro = servico.buscarPorTitulo("Dom Casmurro");

        assertEquals(StatusItem.EMPRESTADO, livro.getStatus());
        assertEquals(LocalDate.of(2026, 10, 30), livro.getDataDevolucaoPrevista());
    }

    @Test
    void emprestarItemJaEmprestadoLancaExcecao()
            throws ItemNaoEncontradoException, ItemIndisponivelException {
        servico.emprestar("Dom Casmurro", ana, LocalDate.of(2026, 10, 16));

        ItemIndisponivelException erro = assertThrows(ItemIndisponivelException.class,
                () -> servico.emprestar("Dom Casmurro", ana, LocalDate.of(2026, 10, 17)));
        assertEquals("Dom Casmurro esta indisponivel (Emprestado)", erro.getMessage());
    }

    @Test
    void buscarUsuarioInexistenteLancaExcecao() {
        UsuarioNaoEncontradoException erro = assertThrows(UsuarioNaoEncontradoException.class,
                () -> servico.buscarUsuario("2026999"));
        assertEquals("Usuario nao encontrado: matricula 2026999", erro.getMessage());
    }

    @Test
    void listarAtrasadosDevolveSoQuemPassouDoPrazo()
            throws ItemNaoEncontradoException, ItemIndisponivelException {
        LocalDate dia16 = LocalDate.of(2026, 10, 16);
        servico.emprestar("Dom Casmurro", ana, dia16);
        servico.emprestar("Central do Brasil", ana, dia16);

        List<ItemAcervo> atrasados = servico.listarAtrasados(LocalDate.of(2026, 10, 20));
        assertEquals(1, atrasados.size());
        assertEquals("Central do Brasil", atrasados.get(0).getTitulo());
    }

    @Test
    void devolverItemNaoEmprestadoLancaExcecao() {
        ItemNaoEmprestadoException erro = assertThrows(ItemNaoEmprestadoException.class,
                () -> servico.devolver("O Cortico", LocalDate.of(2026, 10, 20)));
        assertEquals("O Cortico nao esta emprestado (Disponivel)", erro.getMessage());
    }

    @Test
    void cadastrarMatriculaRepetidaLancaExcecao() {
        int quantidadeAntes = servico.quantidadeUsuarios();

        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> servico.cadastrarUsuario("Outro Nome", "2026101", "Direito", "x@y.com"));

        assertEquals("Matricula ja cadastrada: 2026101", erro.getMessage());
        assertEquals(quantidadeAntes, servico.quantidadeUsuarios());
    }

    @Test
    void listarUsuariosDevolveEmOrdemAlfabetica() {
        List<Usuario> ordenados = servico.listarUsuarios();

        assertEquals(3, ordenados.size());
        assertEquals("Ana Souza", ordenados.get(0).getNome());
        assertEquals("Bruno Lima", ordenados.get(1).getNome());
        assertEquals("Carla Mendes", ordenados.get(2).getNome());
    }
}