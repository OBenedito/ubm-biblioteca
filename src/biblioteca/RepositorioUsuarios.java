package biblioteca;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
            linhas.add(usuario.paraLinha());
        }
        Path pasta = arquivo.getParent();
        if (pasta != null) {
            Files.createDirectories(pasta);
        }
        Files.write(arquivo, linhas);
    }

    public Map<String, Usuario> carregar() throws IOException {
        Map<String, Usuario> usuarios = new LinkedHashMap<>();
        List<String> linhas = Files.readAllLines(arquivo);
        for (int i = 0; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank() || linha.startsWith("#")) {
                continue;
            }
            String[] campos = linha.split(ItemAcervo.SEPARADOR, -1);
            String nome = campos[0];
            String matricula = campos[1];
            String curso = campos.length > 2 ? campos[2] : "";
            String email = campos.length > 3 ? campos[3] : "";

            Usuario usuario = new Usuario(nome, matricula);
            if (!curso.isBlank()) {
                usuario.setCurso(curso);
            }
            if (!email.isBlank()) {
                usuario.setEmail(email);
            }
            usuarios.put(usuario.getMatricula(), usuario);
        }
        return usuarios;
    }
}