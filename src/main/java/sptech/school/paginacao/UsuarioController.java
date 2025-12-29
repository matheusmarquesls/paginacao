package sptech.school.paginacao;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sptech.school.paginacao.entity.Usuario;
import sptech.school.paginacao.service.UsuarioService;

@RestController
@RequestMapping("/api/users")
public class UsuarioController {
    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public Page<Usuario>getUsuarios(
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "5") int size)
    {
        return usuarioService.getUsersPaginated(page,size);

    }


}
