package br.gov.emprel.coreto.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class OportunidadeDTO {
    private Long id;
    private String titulo;
    private String descricao;
    private BigDecimal valor;
    private LocalDate dataFechamento;
    private String urlOriginal;
    private Long fonteId;
    private String status;
    private LocalDateTime createdAt;
    private List<String> tokens; // Apenas nomes dos tokens
    
    // Construtores
    public OportunidadeDTO() {}
    
    public OportunidadeDTO(Long id, String titulo, String descricao, BigDecimal valor, 
                          LocalDate dataFechamento, String urlOriginal, Long fonteId, 
                          String status, LocalDateTime createdAt, List<String> tokens) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.valor = valor;
        this.dataFechamento = dataFechamento;
        this.urlOriginal = urlOriginal;
        this.fonteId = fonteId;
        this.status = status;
        this.createdAt = createdAt;
        this.tokens = tokens;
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
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public List<String> getTokens() { return tokens; }
    public void setTokens(List<String> tokens) { this.tokens = tokens; }
}