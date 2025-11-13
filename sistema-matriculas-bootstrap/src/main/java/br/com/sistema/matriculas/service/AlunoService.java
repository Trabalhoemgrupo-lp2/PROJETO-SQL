package br.com.sistema.matriculas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.sistema.matriculas.model.Aluno;
import br.com.sistema.matriculas.repository.AlunoRepository;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    public void salvar(Aluno aluno) {
        alunoRepository.save(aluno);
    }
}