package br.com.sistema.matriculas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.sistema.matriculas.model.Curso;
import br.com.sistema.matriculas.repository.CursoRepository;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    public void salvar(Curso curso) {
        cursoRepository.save(curso);
    }
}

