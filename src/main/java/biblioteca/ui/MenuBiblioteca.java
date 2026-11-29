package biblioteca.ui;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.springframework.stereotype.Component;
import biblioteca.model.ItemAcervo;
import biblioteca.model.ItemIndisponivelException;
import biblioteca.model.ItemNaoEmprestadoException;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.model.StatusItem;
import biblioteca.model.Usuario;
import biblioteca.model.UsuarioNaoEncontradoException;
import biblioteca.service.BibliotecaService;
import biblioteca.service.EstatisticasService;
import biblioteca.util.Datas;

@Component
public class MenuBiblioteca {

    private final BibliotecaService servico;
    private final EstatisticasService estatisticas;
    private final Scanner entrada = new Scanner(System.in);

    public MenuBiblioteca(BibliotecaService servico, EstatisticasService estatisticas) {
        this.servico = servico;
        this.estatisticas = estatisticas;
    }

    public void executar() {
        int opcao;
        do {
            exibirOpcoes();
            opcao = lerOpcao();
            switch (opcao) {
                case 1 -> listarAcervo();
                case 2 -> buscar();
                case 3 -> emprestar();
                case 4 -> devolver();
                case 5 -> registrarExtravio();
                case 6 -> darBaixaNosExtraviados();
                case 7 -> exibirSituacao();
                case 8 -> exibirAtrasados();
                case 9 -> cadastrarUsuario();
                case 10 -> listarUsuarios();
                case 11 -> exibirEstatisticas();
                case 0 -> salvarESair();
                default -> System.out.println("Opcao invalida: escolha de 0 a 11.");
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
        System.out.println("8 - Itens em atraso");
        System.out.println("9 - Cadastrar usuario");
        System.out.println("10 - Listar usuarios");
        System.out.println("11 - Estatisticas do acervo");
        System.out.println("0 - Salvar e sair");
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

    private LocalDate perguntarData(String rotulo) {
        String texto = perguntar(rotulo + " (dd/mm/aaaa, Enter = hoje): ");
        if (texto.isEmpty()) {
            return LocalDate.now();
        }
        return Datas.ler(texto);
    }

    private void listarAcervo() {
        for (ItemAcervo item : servico.listarItens()) {
            System.out.println(item + " | " + item.calcularPrazoDevolucao() + " dias");
        }
    }

    private void buscar() {
        String titulo = perguntar("Titulo: ");
        try {
            imprimirFicha(servico.buscarPorTitulo(titulo));
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void imprimirFicha(ItemAcervo item) {
        System.out.println("--- " + item.getTipo() + " ---");
        for (Map.Entry<String, String> linha : item.getFicha().entrySet()) {
            System.out.println(String.format("%-7s: %s", linha.getKey(), linha.getValue()));
        }
    }

    private void emprestar() {
        String titulo = perguntar("Titulo: ");
        String matricula = perguntar("Matricula: ");
        try {
            Usuario usuario = servico.buscarUsuario(matricula);
            LocalDate data = perguntarData("Data do emprestimo");
            ItemAcervo item = servico.emprestar(titulo, usuario, data);
            System.out.println(item.getTitulo() + " emprestado a " + usuario.getNome()
                    + " por " + item.calcularPrazoDevolucao() + " dias (devolver ate "
                    + Datas.formatar(item.getDataDevolucaoPrevista()) + ")");
        } catch (ItemNaoEncontradoException | ItemIndisponivelException
                | UsuarioNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (DateTimeParseException e) {
            System.out.println("Erro: data invalida: " + e.getParsedString()
                    + " (use dd/mm/aaaa)");
        }
    }

    private void devolver() {
        String titulo = perguntar("Titulo: ");
        try {
            LocalDate data = perguntarData("Data da devolucao");
            ItemAcervo item = servico.buscarPorTitulo(titulo);
            long atraso = servico.devolver(titulo, data);
            if (atraso > 0) {
                System.out.println(item.getTitulo() + " devolvido com " + atraso + " dia(s) de atraso");
            } else {
                System.out.println(item.getTitulo() + " devolvido");
            }
        } catch (ItemNaoEncontradoException | ItemNaoEmprestadoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (DateTimeParseException e) {
            System.out.println("Erro: data invalida: " + e.getParsedString()
                    + " (use dd/mm/aaaa)");
        }
    }

    private void registrarExtravio() {
        String titulo = perguntar("Titulo: ");
        try {
            ItemAcervo item = servico.registrarExtravio(titulo);
            System.out.println(item.getTitulo() + " registrado como extraviado");
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void darBaixaNosExtraviados() {
        int removidos = servico.darBaixaNosExtraviados();
        System.out.println("Baixa concluida: " + removidos + " item(ns) removido(s)");
        System.out.println("Itens no acervo: " + servico.tamanhoAcervo());
    }

    private void exibirSituacao() {
        Map<StatusItem, Integer> contagem = servico.contarPorStatus();
        for (StatusItem status : StatusItem.values()) {
            System.out.println(status.getDescricao() + ": " + contagem.get(status));
        }
        System.out.println("Itens disponiveis:");
        for (ItemAcervo item : servico.listarDisponiveis()) {
            System.out.println("- " + item);
        }
    }

    private void exibirAtrasados() {
        try {
            LocalDate data = perguntarData("Data de referencia");
            List<ItemAcervo> atrasados = servico.listarAtrasados(data);
            if (atrasados.isEmpty()) {
                System.out.println("Nenhum item em atraso em " + Datas.formatar(data));
            }
            for (ItemAcervo item : atrasados) {
                System.out.println("- " + item + ": " + item.diasDeAtraso(data)
                        + " dia(s) de atraso");
            }
        } catch (DateTimeParseException e) {
            System.out.println("Erro: data invalida: " + e.getParsedString()
                    + " (use dd/mm/aaaa)");
        }
    }

    private void cadastrarUsuario() {
        String nome = perguntar("Nome: ");
        String matricula = perguntar("Matricula: ");
        String curso = perguntar("Curso: ");
        String email = perguntar("Email: ");
        try {
            Usuario usuario = servico.cadastrarUsuario(nome, matricula, curso, email);
            System.out.println("Usuario cadastrado: " + usuario);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarUsuarios() {
        for (Usuario usuario : servico.listarUsuarios()) {
            System.out.println("- " + usuario + " - " + usuario.getCurso());
        }
    }

    private void exibirEstatisticas() {
        try {
            LocalDate data = perguntarData("Data de referencia");
            System.out.println("Emprestados: " + estatisticas.quantidadeEmprestados());
            System.out.println("Atrasados em " + Datas.formatar(data) + ": "
                    + estatisticas.quantidadeAtrasados(data));
            System.out.println("Disponiveis: " + estatisticas.percentualDisponivel() + "%");
        } catch (DateTimeParseException e) {
            System.out.println("Erro: data invalida: " + e.getParsedString()
                    + " (use dd/mm/aaaa)");
        }
    }

    private void salvarESair() {
        try {
            servico.salvar();
            System.out.println("Acervo salvo em " + servico.getNomeArquivoAcervo()
                    + " (" + servico.tamanhoAcervo() + " itens)");
            System.out.println("Usuarios salvos em " + servico.getNomeArquivoUsuarios()
                    + " (" + servico.quantidadeUsuarios() + " usuarios)");
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
        System.out.println("Ate logo!");
    }
}