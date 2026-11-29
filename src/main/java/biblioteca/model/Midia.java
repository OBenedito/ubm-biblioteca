package biblioteca.model;

import java.util.Map;

public final class Midia extends ItemAcervo {

    private String formato;
    private int duracaoMinutos;

    public Midia(String titulo, int ano, String formato, int duracaoMinutos) {
        super(titulo, ano);
        this.formato = formato;
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 3;
    }

    @Override
    public String getTipo() {
        return "Midia";
    }

    @Override
    public Map<String, String> getFicha() {
        Map<String, String> ficha = super.getFicha();
        ficha.put("Formato", formato);
        ficha.put("Duracao", duracaoMinutos + " min");
        return ficha;
    }

    @Override
    public String toString() {
        return super.toString() + " " + formato + ", " + duracaoMinutos + " min";
    }

    public String getFormato() {
        return formato;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }
}