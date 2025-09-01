package br.gov.emprel.coreto.client;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Arrays;

@Component
public class MockApiClient {
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    public List<JsonNode> buscarEditaisMock() {
        try {
            String mockData1 = """
                {
                    "id": "EDITAL-2025-001",
                    "titulo": "Inovação em Inteligência Artificial",
                    "descricao": "Edital para desenvolvimento de soluções em IA para o setor público",
                    "valor": 2000000.00,
                    "dataFechamento": "2025-12-15",
                    "orgao": "Ministério da Ciência e Tecnologia",
                    "url": "https://exemplo.gov.br/edital-ia-2025"
                }
                """;
            
            String mockData2 = """
                {
                    "id": "CHAMADA-2025-002",
                    "titulo": "Sustentabilidade e Energia Renovável",
                    "descricao": "Chamada para projetos de energia limpa e sustentabilidade ambiental",
                    "valor": 1500000.00,
                    "dataFechamento": "2025-11-30",
                    "orgao": "Ministério do Meio Ambiente",
                    "url": "https://exemplo.gov.br/edital-energia-2025"
                }
                """;
            
            JsonNode node1 = objectMapper.readTree(mockData1);
            JsonNode node2 = objectMapper.readTree(mockData2);
            
            return Arrays.asList(node1, node2);
            
        } catch (Exception e) {
            System.err.println("Erro no mock: " + e.getMessage());
            return Arrays.asList();
        }
    }
}