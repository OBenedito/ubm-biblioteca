package biblioteca.model;

public class SalaEstudo implements Emprestavel {

    public static final int PRAZO_RESERVA = 1;

    private final String identificacao;
    private int capacidade;
    private StatusItem status;

    public SalaEstudo(String identificacao, int capacidade) {
        this.identificacao = identificacao;
        this.capacidade = capacidade;
        this.status = StatusItem.DISPONIVEL;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return PRAZO_RESERVA;
    }

    @Override
    public void emprestar(Usuario usuario) {
        if (!status.permiteEmprestimo()) {
            System.out.println(identificacao + ": indisponivel (" + status.getDescricao() + ")");
            return;
        }
        status = StatusItem.EMPRESTADO;
        System.out.println(identificacao + " reservada para " + usuario.getNome()
                + " por " + calcularPrazoDevolucao() + " dia(s)");
    }

    @Override
    public void devolver() {
        status = StatusItem.DISPONIVEL;
        System.out.println(identificacao + " liberada");
    }

    @Override
    public boolean estaDisponivel() {
        return status == StatusItem.DISPONIVEL;
    }

    @Override
    public String toString() {
        return identificacao + " (capacidade " + capacidade + " lugares)";
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public StatusItem getStatus() {
        return status;
    }
}