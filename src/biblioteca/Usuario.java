package biblioteca;

public class Usuario {

    private final String nome;
    private final String matricula;
    private String curso;
    private String email;

    public Usuario(String nome, String matricula) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome obrigatorio");
        }
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matricula obrigatoria");
        }
        this.nome = nome;
        this.matricula = matricula;
    }

    public Usuario(String nome, String matricula, String curso) {
        this(nome, matricula);
        this.curso = curso;
    }

    public Usuario(String nome, String matricula, String curso, String email) {
        this(nome, matricula, curso);
        this.email = email;
    }

    public String paraLinha() {
        String cursoLimpo = (curso == null) ? "" : curso;
        String emailLimpo = (email == null) ? "" : email;
        return nome + ItemAcervo.SEPARADOR
                + matricula + ItemAcervo.SEPARADOR
                + cursoLimpo + ItemAcervo.SEPARADOR
                + emailLimpo;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return nome + " (" + matricula + ")";
    }
}