package biblioteca.service;

import java.time.LocalDate;
import org.springframework.stereotype.Service;
import biblioteca.model.StatusItem;

@Service
public class EstatisticasService {

    private final BibliotecaService servico;

    public EstatisticasService(BibliotecaService servico) {
        this.servico = servico;
    }

    public int quantidadeEmprestados() {
        return servico.contarPorStatus().getOrDefault(StatusItem.EMPRESTADO, 0);
    }

    public int quantidadeAtrasados(LocalDate data) {
        return servico.listarAtrasados(data).size();
    }

    public int percentualDisponivel() {
        int total = servico.tamanhoAcervo();
        if (total == 0) {
            return 0;
        }
        int disponiveis = servico.listarDisponiveis().size();
        return (disponiveis * 100) / total;
    }
}