package biblioteca;

import java.time.LocalDate;

public class Jornal extends ItemAcervo {
    private LocalDate dataEdicao;
    private String editoria;

    public Jornal(String titulo, LocalDate dataEdicao, String editoria) {
        super(titulo, dataEdicao.getYear());
        this.dataEdicao = dataEdicao;
        this.editoria = editoria;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 1;
    }

    @Override
    public String getTipo() {
        return "Jornal";
    }

    @Override
    public String camposDaLinha() {
        return dataEdicao + SEPARADOR + editoria;
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("Data : " + Datas.formatar(dataEdicao));
        System.out.println("Editoria: " + editoria);
    }

    @Override
    public String toString() {
        return super.toString() + " - " + Datas.formatar(dataEdicao) + ", " + editoria;
    }

    public LocalDate getDataEdicao() {
        return dataEdicao;
    }

    public String getEditoria() {
        return editoria;
    }
}