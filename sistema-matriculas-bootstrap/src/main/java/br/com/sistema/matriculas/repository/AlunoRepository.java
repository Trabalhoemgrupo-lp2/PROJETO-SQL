package br.com.sistema.matriculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sistema.matriculas.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}