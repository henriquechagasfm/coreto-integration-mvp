package br.gov.emprel.coreto.model;

import jakarta.persistence.*;

@Entity
@Table(name = "token")
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String nome;
    
    @Column
    private String categoria; // TECNOLOGIA, AREA_CONHECIMENTO, SKILL, etc.
    
    @Column
    private Double peso = 1.0; // Para matchmaking ponderado
    
    // Construtores, getters, setters
    public Token() {}
    
    public Token(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
}