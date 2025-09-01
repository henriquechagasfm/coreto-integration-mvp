
package br.gov.emprel.coreto.model.dto;

import java.util.Set;

public class MatchResultDTO {
    private Long usuarioId;
    private String usuarioNome;
    private String usuarioTipo;
    private OportunidadeDTO oportunidade;
    private Double score;
    private Set<String> tokensComuns;
    private String nivelMatch;
    
    public MatchResultDTO(Long usuarioId, String usuarioNome, String usuarioTipo, 
                         OportunidadeDTO oportunidade, Double score, Set<String> tokensComuns, String nivelMatch) {
        this.usuarioId = usuarioId;
        this.usuarioNome = usuarioNome;
        this.usuarioTipo = usuarioTipo;
        this.oportunidade = oportunidade;
        this.score = score;
        this.tokensComuns = tokensComuns;
        this.nivelMatch = nivelMatch;
    }
    
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    
    public String getUsuarioNome() { return usuarioNome; }
    public void setUsuarioNome(String usuarioNome) { this.usuarioNome = usuarioNome; }
    
    public String getUsuarioTipo() { return usuarioTipo; }
    public void setUsuarioTipo(String usuarioTipo) { this.usuarioTipo = usuarioTipo; }
    
    public OportunidadeDTO getOportunidade() { return oportunidade; }
    public void setOportunidade(OportunidadeDTO oportunidade) { this.oportunidade = oportunidade; }
    
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    
    public Set<String> getTokensComuns() { return tokensComuns; }
    public void setTokensComuns(Set<String> tokensComuns) { this.tokensComuns = tokensComuns; }
    
    public String getNivelMatch() { return nivelMatch; }
    public void setNivelMatch(String nivelMatch) { this.nivelMatch = nivelMatch; }
} 