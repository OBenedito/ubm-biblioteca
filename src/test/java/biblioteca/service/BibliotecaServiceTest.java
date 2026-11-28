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
        acervo.adicionar(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        acervo.adicionar(new Livro("O Cortico", "Aluisio Azevedo", 1890));
        acervo.adicionar(new Midia("Central do Brasil", 1998, "DVD", 113));

        ana = new Usuario("Ana Souza", "2026101");
        Map<String, Usuario> usuarios = new HashMap<>();
        usuarios.put(ana.getMatricula(), ana);

        servico = new BibliotecaService(acervo, usuarios, null, null);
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
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> servico.cadastrarUsuario("Outra Ana", "2026101", "ES", "outra@ubm.br"));
        assertEquals("Matricula ja cadastrada: 2026101", erro.getMessage());
        assertEquals(1, servico.quantidadeUsuarios());
    }

    @Test
    void listarUsuariosEmOrdemAlfabetica() {
        servico.cadastrarUsuario("Carla Dias", "2026103", "ES", "carla@ubm.br");
        servico.cadastrarUsuario("Bruno Lima", "2026102", "SI", "bruno@ubm.br");
        List<Usuario> lista = servico.listarUsuarios();
        assertEquals("Ana Souza", lista.get(0).getNome());
        assertEquals("Bruno Lima", lista.get(1).getNome());
        assertEquals("Carla Dias", lista.get(2).getNome());
    }
}