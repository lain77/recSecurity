package rec.victor.sam.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import rec.victor.sam.dto.request.LoginUserDto;
import rec.victor.sam.dto.response.RecoveryJwtTokenDto;
import rec.victor.sam.entity.Usuario;
import rec.victor.sam.repository.UsuarioRepository;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokenService;

    public UsuarioService(UsuarioRepository usuarioRepository, JwtTokenService jwtTokenService, AuthenticationManager authenticationManager){
        this.usuarioRepository = usuarioRepository;
        this.jwtTokenService = jwtTokenService;
        this.authenticationManager = authenticationManager;
    }

    public List<Usuario> listarUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario salvar(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));
    }

    public RecoveryJwtTokenDto autenticarUsuario(LoginUserDto loginUserDto) {
        //passo1
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken;
        usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginUserDto.login(), loginUserDto.senha());
        //passo2
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        //passo3
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        //passo4
        return new RecoveryJwtTokenDto(jwtTokenService.generateToken(userDetails));
    }
}
