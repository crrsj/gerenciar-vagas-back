package br.com.gerenciamento.repository;

import br.com.gerenciamento.entity.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidatoRepository extends JpaRepository<Candidato,Long> {
}
