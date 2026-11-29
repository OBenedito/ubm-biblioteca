package biblioteca.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import biblioteca.model.StatusItem;
import biblioteca.service.BibliotecaService;
import biblioteca.service.EstatisticasService;

@Controller
public class InicioController {

    private final BibliotecaService servico;
    private final EstatisticasService estatisticas;

    public InicioController(BibliotecaService servico, EstatisticasService estatisticas) {
        this.servico = servico;
        this.estatisticas = estatisticas;
    }

    @GetMapping("/")
    public String inicio(Model modelo) {
        modelo.addAttribute("tamanhoAcervo", servico.tamanhoAcervo());
        modelo.addAttribute("quantidadeUsuarios", servico.quantidadeUsuarios());
        modelo.addAttribute("percentualDisponivel", estatisticas.percentualDisponivel());
        modelo.addAttribute("status", StatusItem.values());
        modelo.addAttribute("contagem", servico.contarPorStatus());
        return "inicio";
    }
}