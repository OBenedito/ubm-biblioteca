package biblioteca.model;

import java.time.LocalDate;
import java.util.Map;
import biblioteca.util.Datas;

public final class Jornal extends ItemAcervo {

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
    public Map<String, String> getFicha() {
        Map<String, String> ficha = super.getFicha();
        ficha.put("Edicao", Datas.formatar(dataEdicao));
        ficha.put("Editoria", editoria);
        return ficha;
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