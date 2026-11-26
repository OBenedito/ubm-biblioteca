package biblioteca;

/**
 * EXERCICIO INDIVIDUAL da Aula 6: escrita pelo estudante, por analogia
 * com ItemNaoEncontradoException. Substitui o null que Map.get devolvia
 * para uma matricula inexistente — o segundo null da Aula 5.
 */
public class UsuarioNaoEncontradoException extends Exception {

    private static final long serialVersionUID = 1L;

    public UsuarioNaoEncontradoException(String matricula) {
        super("Usuario nao encontrado: matricula " + matricula);
    }
}