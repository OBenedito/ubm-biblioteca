package biblioteca.model;

public interface Emprestavel {

    int PRAZO_MAXIMO_DIAS = 30;

    int calcularPrazoDevolucao();

    void emprestar(Usuario usuario);

    void devolver();

    boolean estaDisponivel();

    default boolean dentroDaPolitica() {
        return calcularPrazoDevolucao() <= PRAZO_MAXIMO_DIAS;
    }
}