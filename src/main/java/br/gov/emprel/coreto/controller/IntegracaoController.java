package br.gov.emprel.coreto.controller;

import br.gov.emprel.coreto.service.IntegracaoSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/integracao")
public class IntegracaoController {
    
    @Autowired
    private IntegracaoSchedulerService schedulerService;
    
    @PostMapping("/executar")
    public String executarIntegracao() {
        schedulerService.executarIntegracaoManual();
        return "Integração executada com sucesso!";
    }
}