package biblioteca.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import biblioteca.model.Usuario;

/**
 * Repositorio dos usuarios em arquivo texto (nome; matricula; curso; email).
 * O formato da linha saiu de Usuario e veio para ca na Aula 8.
 */
public class RepositorioUsuarios {

    private static final String CABECALHO = "# nome; matricula; curso; email";
    private final Path arquivo;

    public RepositorioUsuarios(Path arquivo) {
        this.arquivo = arquivo;
    }

    public Path getArquivo() {
        return arquivo;
    }

    public boolean existe() {
        return Files.exists(arquivo);
    }

    public void salvar(Map<String, Usuario> usuarios) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Usuario usuario : usuarios.values()) {
            linhas.add(paraLinha(usuario));
        }
        Path pasta = arquivo.getParent();
        if (pasta != null) {
            Files.createDirectories(pasta);
        }
        Files.write(arquivo, linhas);
    }

    private String paraLinha(Usuario usuario) {
        String sep = RepositorioAcervo.SEPARADOR;
        String cursoLimpo = (usuario.getCurso() == null) ? "" : usuario.getCurso();
        String emailLimpo = (usuario.getEmail() == null) ? "" : usuario.getEmail();
        return usuario.getNome() + sep + usuario.getMatricula() + sep
                + cursoLimpo + sep + emailLimpo;
    }

    public Map<String, Usuario> carregar() throws IOException {
        Map<String, Usuario> usuarios = new HashMap<>();
        for (String linha : Files.readAllLines(arquivo)) {
            if (linha.isBlank() || linha.startsWith("#")) {
                continue;
            }
            String[] campos = linha.split(RepositorioAcervo.SEPARADOR, -1);
            Usuario usuario = new Usuario(campos[0], campos[1], campos[2], campos[3]);
            usuarios.put(usuario.getMatricula(), usuario);
        }
        return usuarios;
    }
}