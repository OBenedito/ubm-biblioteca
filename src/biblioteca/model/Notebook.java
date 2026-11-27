package biblioteca.model;

public class Notebook implements Emprestavel {

    public static final int PRAZO_EMPRESTIMO = 2;

    private final String patrimonio;
    private String marca;
    private StatusItem status;

    public Notebook(String patrimonio, String marca) {
        this.patrimonio = patrimonio;
        this.marca = marca;
        this.status = StatusItem.DISPONIVEL;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return PRAZO_EMPRESTIMO;
    }

    @Override
    public void emprestar(Usuario usuario) {
        if (!status.permiteEmprestimo()) {
            System.out.println(patrimonio + ": indisponivel ("
                    + status.getDescricao() + ")");
            return;
        }
        status = StatusItem.EMPRESTADO;
        System.out.println("Notebook " + patrimonio + " emprestado a "
                + usuario.getNome() + " por " + calcularPrazoDevolucao() + " dias");
    }

    @Override
    public void devolver() {
        status = StatusItem.DISPONIVEL;
        System.out.println("Notebook " + patrimonio + " devolvido");
    }

    @Override
    public boolean estaDisponivel() {
        return status.permiteEmprestimo();
    }

    @Override
    public String toString() {
        return "Notebook " + marca + " (" + patrimonio + ")";
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public String getMarca() {
        return marca;
    }

    public StatusItem getStatus() {
        return status;
    }
}