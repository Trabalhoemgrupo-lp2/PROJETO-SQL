package br.com.sistema.matriculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sistema.matriculas.model.Componente;

public interface ComponenteRepository extends JpaRepository<Componente, Long> { }