package biblioteca;

import java.util.Map;
import java.util.Scanner;

public class MenuBiblioteca {

    private final Acervo acervo;
    private final Map<String, Usuario> usuarios;
    private final Scanner entrada = new Scanner(System.in);

    public MenuBiblioteca(Acervo acervo, Map<String, Usuario> usuarios) {
        this.acervo = acervo;
        this.usuarios = usuarios;
    }

    public void executar() {
        int opcao;
        do {
            exibirOpcoes();
            opcao = lerOpcao();
            switch (opcao) {
                case 1 -> acervo.exibirResumo();
                case 2 -> buscar();
                case 3 -> emprestar();
                case 4 -> devolver();
                case 5 -> registrarExtravio();
                case 6 -> darBaixaNosExtraviados();
                case 7 -> exibirSituacaoAcervo();
                case 0 -> System.out.println("Ate logo!");
                default -> System.out.println("Opcao invalida: escolha de 0 a 7.");
            }
        } while (opcao != 0);
    }

    private void exibirOpcoes() {
        System.out.println();
        System.out.println("===== UBM Biblioteca =====");
        System.out.println("1 - Listar acervo");
        System.out.println("2 - Buscar item por titulo");
        System.out.println("3 - Emprestar item");
        System.out.println("4 - Devolver item");
        System.out.println("5 - Registrar extravio");
        System.out.println("6 - Dar baixa nos extraviados");
        System.out.println("7 - Situacao do acervo");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    private int lerOpcao() {
        String linha = entrada.nextLine();
        try {
            return Integer.parseInt(linha.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String perguntar(String rotulo) {
        System.out.print(rotulo);
        return entrada.nextLine().trim();
    }

    private void buscar() {
        String titulo = perguntar("Titulo: ");
        try {
            ItemAcervo item = acervo.buscarPorTitulo(titulo);
            item.exibirFicha();
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void emprestar() {
        String titulo = perguntar("Titulo: ");
        String matricula = perguntar("Matricula: ");
        try {
            Usuario usuario = buscarUsuario(matricula);
            acervo.emprestar(titulo, usuario);
        } catch (ItemNaoEncontradoException | ItemIndisponivelException
                 | UsuarioNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void devolver() {
        String titulo = perguntar("Titulo: ");
        try {
            acervo.devolver(titulo);
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void registrarExtravio() {
        String titulo = perguntar("Titulo: ");
        try {
            acervo.registrarExtravio(titulo);
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void darBaixaNosExtraviados() {
        int removidos = acervo.removerExtraviados();
        System.out.println("Baixa concluida: " + removidos + " item(ns) removido(s)");
        System.out.println("Itens no acervo: " + acervo.tamanho());
    }

    private void exibirSituacaoAcervo() {
        System.out.println("=== Situacao do acervo ===");
        Map<StatusItem, Integer> porStatus = acervo.contarPorStatus();
        for (Map.Entry<StatusItem, Integer> entry : porStatus.entrySet()) {
            System.out.println(entry.getKey().getDescricao() + ": " + entry.getValue());
        }

        System.out.println("--- Itens disponiveis ---");
        for (ItemAcervo item : acervo.listarDisponiveis()) {
            System.out.println(item);
        }
    }

    private Usuario buscarUsuario(String matricula) throws UsuarioNaoEncontradoException {
        Usuario usuario = usuarios.get(matricula);
        if (usuario == null) {
            throw new UsuarioNaoEncontradoException(matricula);
        }
        return usuario;
    }
}