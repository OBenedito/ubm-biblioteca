package biblioteca.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import biblioteca.model.StatusItem;
import biblioteca.service.BibliotecaService;

@RestController
public class InicioController {

    private final BibliotecaService servico;

    public InicioController(BibliotecaService servico) {
        this.servico = servico;
    }

    @GetMapping("/")
    public String inicio() {
        int emprestados = servico.contarPorStatus().get(StatusItem.EMPRESTADO);
        return "<h1>UBM Biblioteca no ar com Spring Boot!</h1>"
                + "<p>Acervo: " + servico.tamanhoAcervo() + " itens, "
                + emprestados + " emprestado(s). Usuarios: "
                + servico.quantidadeUsuarios() + ".</p>";
    }
}