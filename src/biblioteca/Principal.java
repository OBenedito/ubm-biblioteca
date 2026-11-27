package biblioteca;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Principal {

    public static void main(String[] args) {
        RepositorioAcervo repositorio = new RepositorioAcervo(Path.of("dados", "acervo.csv"));
        RepositorioUsuarios repositorioUsuarios = new RepositorioUsuarios(Path.of("dados", "usuarios.csv"));

        Acervo acervo = carregarOuCriar(repositorio);
        Map<String, Usuario> usuarios = carregarOuCriarUsuarios(repositorioUsuarios);

        MenuBiblioteca menu = new MenuBiblioteca(acervo, usuarios, repositorio, repositorioUsuarios);
        menu.executar();
    }

    private static Acervo carregarOuCriar(RepositorioAcervo repositorio) {
        if (repositorio.existe()) {
            try {
                Acervo acervo = repositorio.carregar();
                System.out.println("Acervo carregado de " + repositorio.getArquivo().getFileName()
                        + ": " + acervo.tamanho() + " itens");
                return acervo;
            } catch (IOException e) {
                System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            }
        }
        Acervo acervo = criarAcervoInicial();
        System.out.println("Primeira execucao: acervo inicial com " + acervo.tamanho() + " itens");
        return acervo;
    }

    private static Map<String, Usuario> carregarOuCriarUsuarios(RepositorioUsuarios repositorioUsuarios) {
        if (repositorioUsuarios.existe()) {
            try {
                Map<String, Usuario> usuarios = repositorioUsuarios.carregar();
                System.out.println("Usuarios carregados de " + repositorioUsuarios.getArquivo().getFileName()
                        + ": " + usuarios.size() + " usuarios");
                return usuarios;
            } catch (IOException e) {
                System.out.println("Erro ao ler usuarios: " + e.getMessage());
            }
        }
        return criarUsuarios();
    }

    private static Acervo criarAcervoInicial() {
        Livro l1 = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Livro l2 = new Livro("O Cortico", "Aluisio Azevedo", 1890);
        l2.setNumeroPaginas(304);
        Livro l3 = new Livro("Memorias Postumas de Bras Cubas",
                "Machado de Assis", 1881, 368);
        Revista r1 = new Revista("Revista UBM Ciencia", 2026, 12, "Semestral");
        Midia m1 = new Midia("Central do Brasil", 1998, "DVD", 113);
        Jornal j1 = new Jornal("Jornal de Barra Mansa", LocalDate.of(2026, 8, 28), "Cidades");

        Acervo acervo = new Acervo();
        acervo.adicionar(l1);
        acervo.adicionar(l2);
        acervo.adicionar(l3);
        acervo.adicionar(r1);
        acervo.adicionar(m1);
        acervo.adicionar(j1);
        return acervo;
    }

    private static Map<String, Usuario> criarUsuarios() {
        Usuario u1 = new Usuario("Ana Souza", "2026101",
                "Engenharia de Software", "ana.souza@aluno.ubm.br");
        Usuario u2 = new Usuario("Bruno Lima", "2026102", "Sistemas de Informacao");
        u2.setEmail("bruno.lima@aluno.ubm.br");

        Map<String, Usuario> usuarios = new HashMap<>();
        usuarios.put(u1.getMatricula(), u1);
        usuarios.put(u2.getMatricula(), u2);
        return usuarios;
    }
}