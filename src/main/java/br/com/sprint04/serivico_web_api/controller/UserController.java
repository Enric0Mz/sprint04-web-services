package br.com.sprint04.servico_web_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
@Tag(name = "Usuários", description = "Endpoints que requerem autenticação.")
@SecurityRequirement(name = "bearerAuth") // Exige autenticação para todos os endpoints neste controller
public class UserController {

    @GetMapping("/me")
    @Operation(summary = "Retorna informações do usuário logado", description = "Endpoint protegido que retorna uma mensagem de boas-vindas para o usuário autenticado.")
    public ResponseEntity<String> getMyInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        String responseMessage = "Olá, " + currentPrincipalName + "! Você está autenticado e acessou um endpoint protegido.";
        return ResponseEntity.ok(responseMessage);
    }
}