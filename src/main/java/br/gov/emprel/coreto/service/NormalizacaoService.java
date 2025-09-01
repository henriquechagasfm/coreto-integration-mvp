package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.Oportunidade;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

@Service
public class NormalizacaoService {
    
    private static final List<DateTimeFormatter> DATE_FORMATTERS = Arrays.asList(
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
        DateTimeFormatter.ofPattern("dd/MM/yyyy"),
        DateTimeFormatter.ofPattern("dd-MM-yyyy"),
        DateTimeFormatter.ofPattern("yyyy/MM/dd")
    );
    
    public Oportunidade normalizarDadosExternos(JsonNode dadosOriginais, Long fonteId) {
        Oportunidade oportunidade = new Oportunidade();
        
        // Normalizar título
        oportunidade.setTitulo(normalizarTitulo(dadosOriginais));
        
        // Normalizar descrição
        oportunidade.setDescricao(normalizarDescricao(dadosOriginais));
        
        // Normalizar valor
        oportunidade.setValor(normalizarValor(dadosOriginais));
        
        // Normalizar data de fechamento
        oportunidade.setDataFechamento(normalizarDataFechamento(dadosOriginais));
        
        // Normalizar URL
        oportunidade.setUrlOriginal(normalizarUrl(dadosOriginais));
        
        // Normalizar identificador externo
        oportunidade.setIdentificadorExterno(normalizarIdentificador(dadosOriginais));
        
        // Definir fonte
        oportunidade.setFonteId(fonteId);
        
        // Status padrão
        oportunidade.setStatus("ATIVO");
        
        return oportunidade;
    }
    
    private String normalizarTitulo(JsonNode dados) {
        // Buscar título em diferentes campos possíveis
        String[] camposTitulo = {"titulo", "title", "nome", "name", "assunto", "subject"};
        
        for (String campo : camposTitulo) {
            if (dados.has(campo) && !dados.get(campo).isNull()) {
                String titulo = dados.get(campo).asText().trim();
                if (!titulo.isEmpty()) {
                    // Limitar tamanho e limpar
                    return limparTexto(titulo, 500);
                }
            }
        }
        
        return "Título não informado";
    }
    
    private String normalizarDescricao(JsonNode dados) {
        String[] camposDescricao = {"descricao", "description", "resumo", "summary", "detalhes", "details"};
        
        StringBuilder descricaoCompleta = new StringBuilder();
        
        for (String campo : camposDescricao) {
            if (dados.has(campo) && !dados.get(campo).isNull()) {
                String desc = dados.get(campo).asText().trim();
                if (!desc.isEmpty()) {
                    if (descricaoCompleta.length() > 0) {
                        descricaoCompleta.append(" | ");
                    }
                    descricaoCompleta.append(desc);
                }
            }
        }
        
        if (descricaoCompleta.length() == 0) {
            return "Descrição não informada";
        }
        
        return limparTexto(descricaoCompleta.toString(), 5000);
    }
    
    private BigDecimal normalizarValor(JsonNode dados) {
        String[] camposValor = {"valor", "value", "orcamento", "budget", "recurso", "montante"};
        
        for (String campo : camposValor) {
            if (dados.has(campo) && !dados.get(campo).isNull()) {
                try {
                    if (dados.get(campo).isNumber()) {
                        double valor = dados.get(campo).asDouble();
                        if (valor > 0) {
                            return BigDecimal.valueOf(valor);
                        }
                    } else {
                        // Tentar extrair número de string
                        String valorStr = dados.get(campo).asText()
                            .replaceAll("[^0-9.,]", "")
                            .replace(",", ".");
                        
                        if (!valorStr.isEmpty()) {
                            return BigDecimal.valueOf(Double.parseDouble(valorStr));
                        }
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Erro ao normalizar valor: " + e.getMessage());
                }
            }
        }
        
        return null; // Valor não informado
    }
    
    private LocalDate normalizarDataFechamento(JsonNode dados) {
        String[] camposData = {
            "dataFechamento", "dateFechamento", "prazoFinal", "deadline", 
            "dataLimite", "dataVencimento", "fim", "end"
        };
        
        for (String campo : camposData) {
            if (dados.has(campo) && !dados.get(campo).isNull()) {
                String dataStr = dados.get(campo).asText().trim();
                
                if (!dataStr.isEmpty()) {
                    LocalDate data = tentarParsearData(dataStr);
                    if (data != null) {
                        return data;
                    }
                }
            }
        }
        
        // Se não encontrou data, usar 1 ano no futuro como padrão
        return LocalDate.now().plusYears(1);
    }
    
    private String normalizarUrl(JsonNode dados) {
        String[] camposUrl = {"url", "link", "website", "site", "endereco", "address"};
        
        for (String campo : camposUrl) {
            if (dados.has(campo) && !dados.get(campo).isNull()) {
                String url = dados.get(campo).asText().trim();
                if (!url.isEmpty()) {
                    // Garantir que tem protocolo
                    if (!url.startsWith("http://") && !url.startsWith("https://")) {
                        url = "https://" + url;
                    }
                    return url;
                }
            }
        }
        
        return "https://exemplo.gov.br/sem-url";
    }
    
    private String normalizarIdentificador(JsonNode dados) {
        String[] camposId = {"id", "codigo", "numero", "identificador", "reference", "ref"};
        
        for (String campo : camposId) {
            if (dados.has(campo) && !dados.get(campo).isNull()) {
                String id = dados.get(campo).asText().trim();
                if (!id.isEmpty()) {
                    return limparTexto(id, 200);
                }
            }
        }
        
        // Gerar ID baseado no título se não encontrar
        return "GEN-" + System.currentTimeMillis();
    }
    
    private LocalDate tentarParsearData(String dataStr) {
        // Remover caracteres especiais e normalizar
        dataStr = dataStr.replaceAll("[^0-9/-]", "").trim();
        
        for (DateTimeFormatter formatter : DATE_FORMATTERS) {
            try {
                return LocalDate.parse(dataStr, formatter);
            } catch (DateTimeParseException e) {
                // Continuar tentando outros formatos
            }
        }
        
        System.err.println("Não foi possível parsear a data: " + dataStr);
        return null;
    }
    
    private String limparTexto(String texto, int maxLength) {
        if (texto == null) return "";
        
        // Remover caracteres especiais e múltiplos espaços
        texto = texto.replaceAll("\\s+", " ")
                    .replaceAll("[^\\p{L}\\p{N}\\p{P}\\p{Z}]", "")
                    .trim();
        
        // Limitar tamanho
        if (texto.length() > maxLength) {
            texto = texto.substring(0, maxLength - 3) + "...";
        }
        
        return texto;
    }
    
    // Método para validar se dados são válidos
    public boolean validarDadosMinimos(JsonNode dados) {
        // Verificar se tem pelo menos título e alguma data
        boolean temTitulo = false;
        boolean temData = false;
        
        String[] camposTitulo = {"titulo", "title", "nome", "name"};
        String[] camposData = {"dataFechamento", "deadline", "prazoFinal"};
        
        for (String campo : camposTitulo) {
            if (dados.has(campo) && !dados.get(campo).asText().trim().isEmpty()) {
                temTitulo = true;
                break;
            }
        }
        
        for (String campo : camposData) {
            if (dados.has(campo) && !dados.get(campo).asText().trim().isEmpty()) {
                temData = true;
                break;
            }
        }
        
        return temTitulo && temData;
    }
}