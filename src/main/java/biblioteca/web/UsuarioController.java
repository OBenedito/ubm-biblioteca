package biblioteca.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import biblioteca.service.BibliotecaService;

@Controller
public class UsuarioController {

    private final BibliotecaService servico;

    public UsuarioController(BibliotecaService servico) {
        this.servico = servico;
    }

    @GetMapping("/usuarios")
    public String listar(Model modelo) {
        modelo.addAttribute("usuarios", servico.listarUsuarios());
        return "usuarios/lista";
    }
}