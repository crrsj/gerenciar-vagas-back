package br.com.gerenciamento.repository;

import br.com.gerenciamento.entity.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaRepository extends JpaRepository<Vaga,Long> {
}
