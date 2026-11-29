package biblioteca.web;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import biblioteca.model.ItemNaoEncontradoException;
import biblioteca.service.BibliotecaService;

@Controller
@RequestMapping("/acervo")
public class AcervoController {

    private final BibliotecaService servico;

    public AcervoController(BibliotecaService servico) {
        this.servico = servico;
    }

    @GetMapping
    public String listar(Model modelo) {
        modelo.addAttribute("itens", servico.listarItens());
        return "acervo/lista";
    }

    @GetMapping("/atrasados")
    public String atrasados(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
            Model modelo) {
        LocalDate referencia = (data == null) ? LocalDate.now() : data;
        modelo.addAttribute("data", referencia);
        modelo.addAttribute("itens", servico.listarAtrasados(referencia));
        return "acervo/atrasados";
    }

    @GetMapping("/{titulo}")
    public String ficha(@PathVariable String titulo, Model modelo)
            throws ItemNaoEncontradoException {
        modelo.addAttribute("item", servico.buscarPorTitulo(titulo));
        return "acervo/ficha";
    }

    @ExceptionHandler(ItemNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String itemNaoEncontrado(ItemNaoEncontradoException e, Model modelo) {
        modelo.addAttribute("mensagem", e.getMessage());
        return "acervo/nao-encontrado";
    }
}