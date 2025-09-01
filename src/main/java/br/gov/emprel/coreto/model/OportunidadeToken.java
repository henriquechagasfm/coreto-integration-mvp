package br.gov.emprel.coreto.model;

import jakarta.persistence.*;

@Entity
@Table(name = "oportunidade_token")
public class OportunidadeToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oportunidade_id", nullable = false)
    private Oportunidade oportunidade;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "token_id", nullable = false)
    private Token token;
    
    @Column
    private Double relevancia = 1.0;
    
    // Construtores, getters, setters
    public OportunidadeToken() {}
    
    public OportunidadeToken(Oportunidade oportunidade, Token token, Double relevancia) {
        this.oportunidade = oportunidade;
        this.token = token;
        this.relevancia = relevancia;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Oportunidade getOportunidade() { return oportunidade; }
    public void setOportunidade(Oportunidade oportunidade) { this.oportunidade = oportunidade; }
    
    public Token getToken() { return token; }
    public void setToken(Token token) { this.token = token; }
    
    public Double getRelevancia() { return relevancia; }
    public void setRelevancia(Double relevancia) { this.relevancia = relevancia; }
}