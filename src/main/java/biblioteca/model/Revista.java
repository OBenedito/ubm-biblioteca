package biblioteca.model;

import java.util.Map;

public final class Revista extends ItemAcervo {

    private int edicao;
    private String periodicidade;

    public Revista(String titulo, int ano, int edicao, String periodicidade) {
        super(titulo, ano);
        this.edicao = edicao;
        this.periodicidade = periodicidade;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return PRAZO_PADRAO;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }

    @Override
    public Map<String, String> getFicha() {
        Map<String, String> ficha = super.getFicha();
        ficha.put("Edicao", String.valueOf(edicao));
        ficha.put("Period.", periodicidade);
        return ficha;
    }

    @Override
    public String toString() {
        return super.toString() + " ed. " + edicao + ", " + periodicidade;
    }

    public int getEdicao() {
        return edicao;
    }

    public String getPeriodicidade() {
        return periodicidade;
    }
}