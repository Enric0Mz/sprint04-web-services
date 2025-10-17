package br.com.sprint04.servico_web_api.controller;

import br.com.sprint04.servico_web_api.dto.AuthResponseDTO;
import br.com.sprint04.servico_web_api.dto.LoginRequestDTO;
import br.com.sprint04.servico_web_api.dto.UserCreateDTO;
import br.com.sprint04.servico_web_api.entity.User;
import br.com.sprint04.servico_web_api.repository.UserRepository;
import br.com.sprint04.servico_web_api.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository repository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody @Valid LoginRequestDTO data){
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.getUsername(), data.getPassword());
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var user = (User) auth.getPrincipal();
        var token = tokenService.generateToken(user);
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid UserCreateDTO data){
        if(this.repository.findByUsername(data.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Erro: Username já está em uso!");
        }

        String encryptedPassword = passwordEncoder.encode(data.getPassword());
        User newUser = new User();
        newUser.setUsername(data.getUsername());
        newUser.setPassword(encryptedPassword);

        this.repository.save(newUser);

        return ResponseEntity.status(201).build();
    }
}