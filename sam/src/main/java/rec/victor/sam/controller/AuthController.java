package rec.victor.sam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import rec.victor.sam.dto.request.LoginUserDto;
import rec.victor.sam.service.JwtTokenService;
import rec.victor.sam.service.UserDetailsImpl;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenService jwtTokenService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginUserDto loginUserDto) {
        var login = new UsernamePasswordAuthenticationToken(loginUserDto.login(), loginUserDto.senha());
        Authentication authentication = authenticationManager.authenticate(login);

        var user = (UserDetailsImpl) authentication.getPrincipal();
        String token = jwtTokenService.generateToken(user);

        Map<String, String> response = Map.of("token", token);
        return ResponseEntity.ok(response);
    }
}
