package br.com.sistema.matriculas.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.sistema.matriculas.model.Componente;
import br.com.sistema.matriculas.model.Curso;
import br.com.sistema.matriculas.repository.ComponenteRepository;
import br.com.sistema.matriculas.repository.CursoRepository;

@Controller
@RequestMapping("/componentes")
public class ComponenteController {

    @Autowired
    private ComponenteRepository componenteRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("componentes", componenteRepository.findAll());
        model.addAttribute("componente", new Componente());
        model.addAttribute("cursos", cursoRepository.findAll());
        return "componentes"; // seu HTML
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Componente componente,
                         @RequestParam("cursoId") Long cursoId,
                         RedirectAttributes ra) {

        Optional<Curso> cursoOpt = cursoRepository.findById(cursoId);
        cursoOpt.ifPresent(componente::setCurso);

        componenteRepository.save(componente);
        ra.addFlashAttribute("success", "Componente salvo com sucesso!");
        return "redirect:/componentes";
    }
}
