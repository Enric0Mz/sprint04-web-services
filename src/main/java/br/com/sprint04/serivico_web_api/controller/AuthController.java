package br.com.sprint04.servico_web_api.controller;

import br.com.sprint04.servico_web_api.dto.AuthResponseDTO;
import br.com.sprint04.servico_web_api.dto.LoginRequestDTO;
import br.com.sprint04.servico_web_api.dto.UserCreateDTO;
import br.com.sprint04.servico_web_api.entity.User;
import br.com.sprint04.servico_web_api.repository.UserRepository;
import br.com.sprint04.servico_web_api.security.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Autenticação", description = "Endpoints para registro e login de usuários.")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserRepository repository;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(summary = "Realiza o login do usuário", description = "Autentica um usuário com base no username e senha e retorna um token JWT.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login bem-sucedido, token retornado."),
            @ApiResponse(responseCode = "403", description = "Credenciais inválidas.")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody @Valid LoginRequestDTO data){
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.getUsername(), data.getPassword());
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var user = (User) auth.getPrincipal();
        var token = tokenService.generateToken(user);
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }

    @Operation(summary = "Registra um novo usuário", description = "Cria um novo usuário no sistema com as credenciais fornecidas.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuário registrado com sucesso."),
            @ApiResponse(responseCode = "400", description = "Username já está em uso.")
    })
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