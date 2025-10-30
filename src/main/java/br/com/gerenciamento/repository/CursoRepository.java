package br.com.gerenciamento.repository;

import br.com.gerenciamento.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso,Long> {
}
