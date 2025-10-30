package rec.victor.sam.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rec.victor.sam.dto.request.LoginUserDto;
import rec.victor.sam.dto.request.UsuarioDTORequest;
import rec.victor.sam.dto.response.RecoveryJwtTokenDto;
import rec.victor.sam.entity.Usuario;
import rec.victor.sam.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin("*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping("Listar")
    public ResponseEntity<List<Usuario>> listarTodos(){
        List<Usuario>usuarios =usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping("Criar")
    public ResponseEntity<Usuario> criarUsuario(@RequestBody UsuarioDTORequest request){
        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario.setLogin(request.getLogin());
        usuario.setSenha(request.getSenha());
        usuario.setStatus(request.getStatus());
        usuario.setRoles(request.getRole());

        Usuario novoUsuario = usuarioService.salvar(usuario);
        return ResponseEntity.ok(novoUsuario);
    }

    @PostMapping("/login")
    public ResponseEntity<RecoveryJwtTokenDto> loginUsuario(@RequestBody LoginUserDto loginUserDto){
        RecoveryJwtTokenDto tokenDto = usuarioService.autenticarUsuario(loginUserDto);
        return new ResponseEntity<>(tokenDto, HttpStatus.OK);
    }
}
