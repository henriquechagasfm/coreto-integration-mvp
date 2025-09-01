package br.gov.emprel.coreto.controller;

import br.gov.emprel.coreto.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private JwtService jwtService;
    
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        
        // Validação simples para MVP
        if ("admin@coreto.gov.br".equals(email) && "123456".equals(password)) {
            String token = jwtService.generateToken(email);
            return Map.of("token", token, "message", "Login realizado com sucesso");
        }
        
        throw new RuntimeException("Credenciais inválidas");
    }
    
    @PostMapping("/validate")
    public Map<String, String> validateToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        
        if (jwtService.validateToken(token)) {
            String username = jwtService.getUsernameFromToken(token);
            return Map.of("valid", "true", "username", username);
        }
        
        return Map.of("valid", "false");
    }
}