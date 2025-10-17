package br.com.sprint04.servico_web_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UserController {

    @GetMapping("/me")
    public ResponseEntity<String> getMyInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        
        String responseMessage = "Olá, " + currentPrincipalName + "! Você está autenticado e acessou um endpoint protegido.";
        
        return ResponseEntity.ok(responseMessage);
    }
}