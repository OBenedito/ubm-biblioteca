package biblioteca;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RepositorioAcervo {

    private static final String CABECALHO = "# tipo; titulo; ano; status; devolucao; campos do tipo";
    private final Path arquivo;

    public RepositorioAcervo(Path arquivo) {
        this.arquivo = arquivo;
    }

    public Path getArquivo() {
        return arquivo;
    }

    public boolean existe() {
        return Files.exists(arquivo);
    }

    public void salvar(Acervo acervo) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (ItemAcervo item : acervo.getItens()) {
            linhas.add(item.paraLinha());
        }
        Path pasta = arquivo.getParent();
        if (pasta != null) {
            Files.createDirectories(pasta);
        }
        Files.write(arquivo, linhas);
    }

    public Acervo carregar() throws IOException {
        Acervo acervo = new Acervo();
        List<String> linhas = Files.readAllLines(arquivo);
        for (int i = 0; i < linhas.size(); i++) {
            int numeroLinha = i + 1;
            String linha = linhas.get(i);
            if (linha.isBlank() || linha.startsWith("#")) {
                continue;
            }
            try {
                acervo.adicionar(criarItem(linha));
            } catch (IllegalArgumentException | IndexOutOfBoundsException | DateTimeException e) {
                System.out.println("Linha " + numeroLinha + " ignorada: " + e.getMessage());
            }
        }
        return acervo;
    }

    private ItemAcervo criarItem(String linha) {
        String[] campos = linha.split(ItemAcervo.SEPARADOR, -1);
        String titulo = campos[1];
        int ano = Integer.parseInt(campos[2]);

        ItemAcervo item = switch (campos[0]) {
            case "Livro" -> new Livro(titulo, campos[5], ano, Integer.parseInt(campos[6]));
            case "Revista" -> new Revista(titulo, ano, Integer.parseInt(campos[5]), campos[6]);
            case "Midia" -> new Midia(titulo, ano, campos[5], Integer.parseInt(campos[6]));
            case "Jornal" -> new Jornal(titulo, LocalDate.parse(campos[5]), campos[6]);
            default -> throw new IllegalArgumentException("Tipo desconhecido: " + campos[0]);
        };

        StatusItem status = StatusItem.valueOf(campos[3]);
        LocalDate devolucao = campos[4].isEmpty() ? null : LocalDate.parse(campos[4]);
        item.restaurarSituacao(status, devolucao);
        return item;
    }
}