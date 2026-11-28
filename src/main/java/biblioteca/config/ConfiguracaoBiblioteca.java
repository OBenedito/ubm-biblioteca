package biblioteca.config;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import biblioteca.model.Acervo;
import biblioteca.model.Jornal;
import biblioteca.model.Livro;
import biblioteca.model.Midia;
import biblioteca.model.Revista;
import biblioteca.model.Usuario;
import biblioteca.repository.RepositorioAcervo;
import biblioteca.repository.RepositorioUsuarios;

@Configuration
public class ConfiguracaoBiblioteca {

    @Bean
    public Acervo acervo(RepositorioAcervo repositorio) {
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

    @Bean
    public Map<String, Usuario> usuarios(RepositorioUsuarios repositorio) {
        if (repositorio.existe()) {
            try {
                Map<String, Usuario> usuarios = repositorio.carregar();
                System.out.println("Usuarios carregados de " + repositorio.getArquivo().getFileName()
                        + ": " + usuarios.size() + " usuarios");
                return usuarios;
            } catch (IOException e) {
                System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            }
        }
        Map<String, Usuario> usuarios = criarUsuarios();
        System.out.println("Primeira execucao: cadastro inicial com " + usuarios.size() + " usuarios");
        return usuarios;
    }

    private Acervo criarAcervoInicial() {
        Livro l1 = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Livro l2 = new Livro("O Cortico", "Aluisio Azevedo", 1890);
        l2.setNumeroPaginas(304);
        Livro l3 = new Livro("Memorias Postumas de Bras Cubas", "Machado de Assis", 1881, 368);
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

    private Map<String, Usuario> criarUsuarios() {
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