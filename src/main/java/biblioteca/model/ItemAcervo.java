package biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import biblioteca.util.Datas;

public abstract sealed class ItemAcervo implements Emprestavel, Comparable<ItemAcervo>
        permits Livro, Revista, Midia, Jornal {

    public static final int PRAZO_PADRAO = 7;
    private static int totalItens = 0;

    private final String titulo;
    private final int anoPublicacao;
    private StatusItem status;
    private LocalDate dataDevolucaoPrevista;

    public ItemAcervo(String titulo) {
        this(titulo, 0);
    }

    public ItemAcervo(String titulo, int anoPublicacao) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Titulo obrigatorio");
        }
        if (anoPublicacao < 0) {
            throw new IllegalArgumentException("Ano invalido: " + anoPublicacao);
        }
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.status = StatusItem.DISPONIVEL;
        totalItens++;
    }

    public abstract int calcularPrazoDevolucao();

    public abstract String getTipo();

    public Map<String, String> getFicha() {
        Map<String, String> ficha = new LinkedHashMap<>();
        ficha.put("Titulo", titulo);
        ficha.put("Ano", String.valueOf(anoPublicacao));
        ficha.put("Status", status.getDescricao());
        if (dataDevolucaoPrevista != null) {
            ficha.put("Devolver", Datas.formatar(dataDevolucaoPrevista));
        }
        return ficha;
    }

    @Override
    public void emprestar(Usuario usuario) {
        emprestar(usuario, LocalDate.now());
    }

    public void emprestar(Usuario usuario, LocalDate dataEmprestimo) {
        if (!status.permiteEmprestimo()) {
            throw new IllegalStateException(
                    titulo + ": indisponivel (" + status.getDescricao() + ")");
        }
        status = StatusItem.EMPRESTADO;
        dataDevolucaoPrevista = dataEmprestimo.plusDays(calcularPrazoDevolucao());
    }

    @Override
    public void devolver() {
        devolver(LocalDate.now());
    }

    public long devolver(LocalDate dataDevolucao) {
        long atraso = diasDeAtraso(dataDevolucao);
        status = StatusItem.DISPONIVEL;
        dataDevolucaoPrevista = null;
        return atraso;
    }

    public long diasDeAtraso(LocalDate data) {
        if (dataDevolucaoPrevista == null || !data.isAfter(dataDevolucaoPrevista)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(dataDevolucaoPrevista, data);
    }

    public boolean estaAtrasado(LocalDate data) {
        return diasDeAtraso(data) > 0;
    }

    public void registrarExtravio() {
        status = StatusItem.EXTRAVIADO;
        dataDevolucaoPrevista = null;
    }

    public void restaurarSituacao(StatusItem status, LocalDate dataDevolucaoPrevista) {
        if (status == null) {
            throw new IllegalArgumentException("Status obrigatorio: " + titulo);
        }
        if (status == StatusItem.EMPRESTADO && dataDevolucaoPrevista == null) {
            throw new IllegalArgumentException("Item emprestado sem data de devolucao: " + titulo);
        }
        if (status != StatusItem.EMPRESTADO && dataDevolucaoPrevista != null) {
            throw new IllegalArgumentException("Data de devolucao em item nao emprestado: " + titulo);
        }
        this.status = status;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    @Override
    public boolean estaDisponivel() {
        return status == StatusItem.DISPONIVEL;
    }

    @Override
    public String toString() {
        return titulo + " (" + anoPublicacao + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ItemAcervo outro = (ItemAcervo) obj;
        return titulo.equals(outro.titulo) && anoPublicacao == outro.anoPublicacao;
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, anoPublicacao);
    }

    @Override
    public int compareTo(ItemAcervo outro) {
        int porTitulo = titulo.compareTo(outro.titulo);
        if (porTitulo != 0) {
            return porTitulo;
        }
        return Integer.compare(anoPublicacao, outro.anoPublicacao);
    }

    public static int getTotalItens() {
        return totalItens;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public StatusItem getStatus() {
        return status;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }
}