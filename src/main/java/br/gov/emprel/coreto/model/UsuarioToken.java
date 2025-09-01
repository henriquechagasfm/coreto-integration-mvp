package br.gov.emprel.coreto.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario_token")
public class UsuarioToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "token_id", nullable = false)
    private Token token;
    
    @Column
    private Double relevancia = 1.0; // Relevância desse token para esse usuário
    
    // Construtores, getters, setters
    public UsuarioToken() {}
    
    public UsuarioToken(Usuario usuario, Token token, Double relevancia) {
        this.usuario = usuario;
        this.token = token;
        this.relevancia = relevancia;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    
    public Token getToken() { return token; }
    public void setToken(Token token) { this.token = token; }
    
    public Double getRelevancia() { return relevancia; }
    public void setRelevancia(Double relevancia) { this.relevancia = relevancia; }
}