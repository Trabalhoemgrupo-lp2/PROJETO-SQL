package br.com.sistema.matriculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sistema.matriculas.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
