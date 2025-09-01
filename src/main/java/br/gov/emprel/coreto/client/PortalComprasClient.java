package br.gov.emprel.coreto.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.ArrayList;

@Component
public class PortalComprasClient {
    
    @Autowired
    private ApiClient apiClient;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private static final String BASE_URL = "http://localhost:3000";
    
    public List<JsonNode> buscarLicitacoes() {
        try {
            String url = BASE_URL + "/api/licitacoes";
            
            String response = apiClient.getString(url)
                    .onErrorReturn("{\"data\": []}")
                    .block();
            
            JsonNode rootNode = objectMapper.readTree(response);
            JsonNode dataNode = rootNode.path("data");
            
            List<JsonNode> licitacoes = new ArrayList<>();
            if (dataNode.isArray()) {
                dataNode.forEach(licitacoes::add);
            }
            
            System.out.println("Encontradas " + licitacoes.size() + " licitações");
            return licitacoes;
            
        } catch (Exception e) {
            System.err.println("Erro ao buscar licitações: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}