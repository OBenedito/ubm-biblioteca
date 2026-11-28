package biblioteca.service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import biblioteca.model.Acervo;
import biblioteca.model.ItemAcervo;
import biblioteca.model.ItemIndisponivelException;
import biblioteca.model.ItemNaoEmprestadoException;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.model.StatusItem;
import biblioteca.model.Usuario;
import biblioteca.model.UsuarioNaoEncontradoException;
import biblioteca.repository.RepositorioAcervo;
import biblioteca.repository.RepositorioUsuarios;

/**
 * Camada de SERVICO: regras de uso do sistema.
 * 1) NAO conversa com o usuario (sem Scanner e sem System.out).
 * 2) NAO sabe como os dados sao gravados (delega aos repositorios).
 */
public class BibliotecaService {

    private final Acervo acervo;
    private final Map<String, Usuario> usuarios;
    private final RepositorioAcervo repositorioAcervo;
    private final RepositorioUsuarios repositorioUsuarios;

    public BibliotecaService(Acervo acervo, Map<String, Usuario> usuarios,
                             RepositorioAcervo repositorioAcervo,
                             RepositorioUsuarios repositorioUsuarios) {
        this.acervo = acervo;
        this.usuarios = usuarios;
        this.repositorioAcervo = repositorioAcervo;
        this.repositorioUsuarios = repositorioUsuarios;
    }

    public List<ItemAcervo> listarItens() {
        return acervo.getItens();
    }

    public ItemAcervo buscarPorTitulo(String titulo) throws ItemNaoEncontradoException {
        return acervo.buscarPorTitulo(titulo);
    }

    public Usuario buscarUsuario(String matricula) throws UsuarioNaoEncontradoException {
        Usuario usuario = usuarios.get(matricula);
        if (usuario == null) {
            throw new UsuarioNaoEncontradoException(matricula);
        }
        return usuario;
    }

    public Usuario cadastrarUsuario(String nome, String matricula, String curso, String email) {
        if (usuarios.containsKey(matricula)) {
            throw new IllegalArgumentException("Matricula ja cadastrada: " + matricula);
        }
        Usuario usuario = new Usuario(nome, matricula, curso, email);
        usuarios.put(usuario.getMatricula(), usuario);
        return usuario;
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>(usuarios.values());
        Comparator<Usuario> porNome = (a, b) -> a.getNome().compareTo(b.getNome());
        Collections.sort(lista, porNome);
        return lista;
    }

    public Map<StatusItem, Integer> contarPorStatus() {
        return acervo.contarPorStatus();
    }

    public List<ItemAcervo> listarDisponiveis() {
        return acervo.listarDisponiveis();
    }

    public List<ItemAcervo> listarAtrasados(LocalDate data) {
        return acervo.listarAtrasados(data);
    }

    public int tamanhoAcervo() {
        return acervo.tamanho();
    }

    public int quantidadeUsuarios() {
        return usuarios.size();
    }

    public void emprestar(String titulo, Usuario usuario, LocalDate data)
            throws ItemNaoEncontradoException, ItemIndisponivelException {
        ItemAcervo item = acervo.buscarPorTitulo(titulo);
        if (!item.estaDisponivel()) {
            throw new ItemIndisponivelException(item);
        }
        item.emprestar(usuario, data);
    }

    public void devolver(String titulo, LocalDate data)
            throws ItemNaoEncontradoException, ItemNaoEmprestadoException {
        ItemAcervo item = acervo.buscarPorTitulo(titulo);
        if (item.getStatus() != StatusItem.EMPRESTADO) {
            throw new ItemNaoEmprestadoException(item);
        }
        item.devolver(data);
    }

    public void registrarExtravio(String titulo) throws ItemNaoEncontradoException {
        acervo.buscarPorTitulo(titulo).registrarExtravio();
    }

    public int darBaixaNosExtraviados() {
        return acervo.removerExtraviados();
    }

    public void salvar() throws IOException {
        repositorioAcervo.salvar(acervo);
        repositorioUsuarios.salvar(usuarios);
    }

    public String getNomeArquivoAcervo() {
        return repositorioAcervo.getArquivo().getFileName().toString();
    }

    public String getNomeArquivoUsuarios() {
        return repositorioUsuarios.getArquivo().getFileName().toString();
    }
}