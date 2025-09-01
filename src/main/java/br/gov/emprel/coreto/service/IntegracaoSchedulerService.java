package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.client.MockApiClient;
import br.gov.emprel.coreto.client.PortalComprasClient;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IntegracaoSchedulerService {
    
    @Autowired
    private ProcessamentoOportunidadeService processamentoService;
    
    @Autowired(required = false)
    private MockApiClient mockApiClient;
    
    @Autowired
    private PortalComprasClient portalComprasClient;
    
    //30 minutos
    @Scheduled(fixedRate = 1800000)
    public void executarIntegracaoAutomatica() {
        System.out.println("=== INICIANDO INTEGRAÇÃO AUTOMÁTICA ===");
        
        try {
            //Buscar do Mock (MVP)
            if (mockApiClient != null) {
                integrarMockData();
            }
            
            // 2. Buscar do da API externa mockoon
            integrarPortalCompras();
            
            System.out.println("=== INTEGRAÇÃO CONCLUÍDA COM SUCESSO ===");
            
        } catch (Exception e) {
            System.err.println("Erro na integração: " + e.getMessage());
        }
    }
    
    private void integrarMockData() {
        System.out.println("Integrando dados mock...");
        
        List<JsonNode> editais = mockApiClient.buscarEditaisMock();
        
        editais.forEach(edital -> {
            try {
                processamentoService.processarOportunidadeExterna(edital, 1L);
                System.out.println("Mock processado: " + edital.get("titulo").asText());
            } catch (Exception e) {
                System.err.println("Erro ao processar mock: " + e.getMessage());
            }
        });
    }
    
    private void integrarPortalCompras() {
        System.out.println("Integrando Portal de Compras...");
        
        List<JsonNode> licitacoes = portalComprasClient.buscarLicitacoes();
        
        licitacoes.forEach(licitacao -> {
            try {
                processamentoService.processarOportunidadeExterna(licitacao, 2L);
                System.out.println("Licitação processada: " + licitacao.path("titulo").asText());
            } catch (Exception e) {
                System.err.println("Erro ao processar licitação: " + e.getMessage());
            }
        });
    }
    
    // Método manual para teste
    public void executarIntegracaoManual() {
        System.out.println("=== INTEGRAÇÃO MANUAL INICIADA ===");
        executarIntegracaoAutomatica();
    }
}