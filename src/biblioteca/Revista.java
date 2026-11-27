package biblioteca;

public class Revista extends ItemAcervo {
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
    public String camposDaLinha() {
        return edicao + SEPARADOR + periodicidade;
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("Edicao : " + edicao);
        System.out.println("Period. : " + periodicidade);
    }

    @Override
    public String toString() {
        return super.toString() + " - ed. " + edicao + ", " + periodicidade;
    }

    public int getEdicao() {
        return edicao;
    }

    public String getPeriodicidade() {
        return periodicidade;
    }
}