package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.*;
import br.gov.emprel.coreto.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.*;

@Service
public class TokenizacaoService {
    
    @Autowired
    private TokenRepository tokenRepository;
    
    // Palavras-chave por categoria
    private static final Map<String, List<String>> CATEGORIAS_TOKENS = Map.of(
        "TECNOLOGIA", Arrays.asList("ia", "machine learning", "blockchain", "iot", "api", "mobile", "web", "cloud", "devops"),
        "AREA", Arrays.asList("saude", "educacao", "sustentabilidade", "energia", "agricultura", "financas", "logistica", "governo"),
        "SKILL", Arrays.asList("desenvolvimento", "pesquisa", "inovacao", "gestao", "analise", "consultoria", "mentoria")
    );
    
    public List<Token> extrairTokensDeTexto(String texto) {
        List<Token> tokensEncontrados = new ArrayList<>();
        String textoLimpo = texto.toLowerCase().replaceAll("[^a-záçãoêéèíîóôõúû\\s]", "");
        
        CATEGORIAS_TOKENS.forEach((categoria, palavras) -> {
            palavras.forEach(palavra -> {
                if (textoLimpo.contains(palavra)) {
                    Token token = tokenRepository.findByNome(palavra)
                        .orElseGet(() -> {
                            Token novoToken = new Token(palavra, categoria);
                            return tokenRepository.save(novoToken);
                        });
                    tokensEncontrados.add(token);
                }
            });
        });
        
        return tokensEncontrados;
    }
    
    public void vincularTokensAOportunidade(Oportunidade oportunidade, JsonNode dadosExternos) {
    StringBuilder textoCompleto = new StringBuilder();
    textoCompleto.append(oportunidade.getTitulo()).append(" ");
    textoCompleto.append(oportunidade.getDescricao()).append(" ");

    // Extrair mais campos do JSON se existirem
    if (dadosExternos.has("tags")) {
        textoCompleto.append(dadosExternos.get("tags").asText()).append(" ");
    }
    if (dadosExternos.has("area")) {
        textoCompleto.append(dadosExternos.get("area").asText()).append(" ");
    }

    List<Token> tokensExtraidos = extrairTokensDeTexto(textoCompleto.toString());

    for (Token token : tokensExtraidos) {
        boolean jaExiste = oportunidade.getTokens().stream()
            .anyMatch(opToken -> opToken.getToken().equals(token));

        if (!jaExiste) {
            OportunidadeToken oportunidadeToken = new OportunidadeToken(oportunidade, token, 1.0);
            oportunidade.getTokens().add(oportunidadeToken);
        }
    }
}
}