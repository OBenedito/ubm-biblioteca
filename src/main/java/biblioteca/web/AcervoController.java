package biblioteca.web;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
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