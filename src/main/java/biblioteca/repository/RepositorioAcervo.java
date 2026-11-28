package biblioteca.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import biblioteca.model.Acervo;
import biblioteca.model.ItemAcervo;
import biblioteca.model.Jornal;
import biblioteca.model.Livro;
import biblioteca.model.Midia;
import biblioteca.model.Revista;
import biblioteca.model.StatusItem;

@Repository
public class RepositorioAcervo {

    public static final String SEPARADOR = ";";
    private static final String CABECALHO = "# tipo; titulo; ano; status; devolucao; campos do tipo";
    private final Path arquivo;

    public RepositorioAcervo(@Value("${biblioteca.arquivo.acervo}") Path arquivo) {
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
            linhas.add(paraLinha(item));
        }
        Path pasta = arquivo.getParent();
        if (pasta != null) {
            Files.createDirectories(pasta);
        }
        Files.write(arquivo, linhas);
    }

    private String paraLinha(ItemAcervo item) {
        LocalDate prevista = item.getDataDevolucaoPrevista();
        String devolucao = (prevista == null) ? "" : prevista.toString();
        return item.getTipo() + SEPARADOR + item.getTitulo() + SEPARADOR + item.getAnoPublicacao()
                + SEPARADOR + item.getStatus().name() + SEPARADOR + devolucao
                + SEPARADOR + camposDoTipo(item);
    }

    private String camposDoTipo(ItemAcervo item) {
        return switch (item) {
            case Livro l -> l.getAutor() + SEPARADOR + l.getNumeroPaginas();
            case Revista r -> r.getEdicao() + SEPARADOR + r.getPeriodicidade();
            case Midia m -> m.getFormato() + SEPARADOR + m.getDuracaoMinutos();
            case Jornal j -> j.getDataEdicao() + SEPARADOR + j.getEditoria();
        };
    }

    public Acervo carregar() throws IOException {
        Acervo acervo = new Acervo();
        List<String> linhas = Files.readAllLines(arquivo);
        for (int i = 0; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank() || linha.startsWith("#")) {
                continue;
            }
            try {
                acervo.adicionar(criarItem(linha));
            } catch (IllegalArgumentException | IndexOutOfBoundsException
                    | DateTimeException e) {
                System.out.println("Linha " + (i + 1) + " ignorada: " + e.getMessage());
            }
        }
        return acervo;
    }

    private ItemAcervo criarItem(String linha) {
        String[] campos = linha.split(SEPARADOR, -1);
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