package br.com.sistema.matriculas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sistema.matriculas.model.Aluno;
import br.com.sistema.matriculas.model.Matricula;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByAluno(Aluno aluno);
}

