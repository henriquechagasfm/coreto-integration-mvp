package br.gov.emprel.coreto.model.dto;

import br.gov.emprel.coreto.model.*;
import java.util.Set;

public class MatchResult {
    private Usuario usuario;
    private Oportunidade oportunidade;
    private Double score;
    private Set<String> tokensComuns;
    private String nivelMatch;
    
    public MatchResult(Usuario usuario, Oportunidade oportunidade, Double score, Set<String> tokensComuns) {
        this.usuario = usuario;
        this.oportunidade = oportunidade;
        this.score = score;
        this.tokensComuns = tokensComuns;
        this.nivelMatch = calcularNivelMatch(score);
    }
    
    private String calcularNivelMatch(Double score) {
        if (score >= 0.8) return "EXCELENTE";
        if (score >= 0.6) return "BOM";
        if (score >= 0.4) return "REGULAR";
        if (score >= 0.2) return "BAIXO";
        return "MUITO_BAIXO";
    }
    
    // Getters e Setters
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    
    public Oportunidade getOportunidade() { return oportunidade; }
    public void setOportunidade(Oportunidade oportunidade) { this.oportunidade = oportunidade; }
    
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    
    public Set<String> getTokensComuns() { return tokensComuns; }
    public void setTokensComuns(Set<String> tokensComuns) { this.tokensComuns = tokensComuns; }
    
    public String getNivelMatch() { return nivelMatch; }
    public void setNivelMatch(String nivelMatch) { this.nivelMatch = nivelMatch; }
}