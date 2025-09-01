package br.gov.emprel.coreto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.gov.emprel.coreto.model.Oportunidade;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface OportunidadeRepository extends JpaRepository<Oportunidade, Long> {
    
    List<Oportunidade> findByStatus(String status);
    
    List<Oportunidade> findByDataFechamentoAfter(LocalDate data);
    
    @Query("SELECT o FROM Oportunidade o WHERE o.dataFechamento >= CURRENT_DATE ORDER BY o.dataFechamento")
    List<Oportunidade> findOportunidadesAbertas();

    Optional<Oportunidade> findByIdentificadorExterno(String identificadorExterno);
}