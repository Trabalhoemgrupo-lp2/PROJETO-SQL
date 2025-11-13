package br.com.sistema.matriculas.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.sistema.matriculas.model.Componente;
import br.com.sistema.matriculas.model.Turma;
import br.com.sistema.matriculas.repository.ComponenteRepository;
import br.com.sistema.matriculas.repository.TurmaRepository;

@Controller
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaRepository turmaRepository;
    private final ComponenteRepository componenteRepository;

    public TurmaController(TurmaRepository turmaRepository, ComponenteRepository componenteRepository) {
        this.turmaRepository = turmaRepository;
        this.componenteRepository = componenteRepository;
    }

    // Exibe a página de turmas
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("turmas", turmaRepository.findAll());
        model.addAttribute("turma", new Turma());
        model.addAttribute("componentes", componenteRepository.findAll()); // para o <select>
        return "turmas"; // nome do arquivo HTML (turmas.html)
    }

    // Salva uma nova turma
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Turma turma,
                         @RequestParam("componente") Long componenteId,
                         RedirectAttributes redirectAttributes) {

        try {
            Optional<Componente> componenteOpt = componenteRepository.findById(componenteId);

            if (componenteOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Componente inválido!");
                return "redirect:/turmas";
            }

            turma.setComponente(componenteOpt.get());
            turmaRepository.save(turma);
            redirectAttributes.addFlashAttribute("success", "Turma salva com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao salvar turma!");
        }

        return "redirect:/turmas";
    }
}
