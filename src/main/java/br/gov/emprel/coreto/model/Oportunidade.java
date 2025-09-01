// model/Oportunidade.java
package br.gov.emprel.coreto.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "oportunidade")
public class Oportunidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 500)
    private String titulo;
    
    @Column(columnDefinition = "TEXT")
    private String descricao;
    
    @Column
    private BigDecimal valor;
    
    @Column(name = "data_fechamento", nullable = false)
    private LocalDate dataFechamento;
    
    @Column(name = "url_original", nullable = false, columnDefinition = "TEXT")
    private String urlOriginal;
    
    @Column(name = "fonte_id", nullable = false)
    private Long fonteId;
    
    @Column(name = "categoria_id")
    private Long categoriaId;
    
    @Column(length = 50)
    private String status = "ATIVO";
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();


    @OneToMany(mappedBy = "oportunidade", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<OportunidadeToken> tokens = new HashSet<>();

    @Column(name = "identificador_externo", length = 200)
    private String identificadorExterno;


    // Construtores
    public Oportunidade() {}
    
    public Oportunidade(String titulo, String descricao, BigDecimal valor, 
                       LocalDate dataFechamento, String urlOriginal, Long fonteId) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.valor = valor;
        this.dataFechamento = dataFechamento;
        this.urlOriginal = urlOriginal;
        this.fonteId = fonteId;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    
    public LocalDate getDataFechamento() { return dataFechamento; }
    public void setDataFechamento(LocalDate dataFechamento) { this.dataFechamento = dataFechamento; }
    
    public String getUrlOriginal() { return urlOriginal; }
    public void setUrlOriginal(String urlOriginal) { this.urlOriginal = urlOriginal; }
    
    public Long getFonteId() { return fonteId; }
    public void setFonteId(Long fonteId) { this.fonteId = fonteId; }
    
    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Set<OportunidadeToken> getTokens() { return tokens; }
    public void setTokens(Set<OportunidadeToken> tokens) { this.tokens = tokens; }

    public String getIdentificadorExterno() { return identificadorExterno; }
    public void setIdentificadorExterno(String identificadorExterno) { this.identificadorExterno = identificadorExterno; }
    
}