package ApiAgendamento.controller;

import ApiAgendamento.dto.ProfissionalDTO;
import ApiAgendamento.dto.ProfissionalRespostaDTO;
import ApiAgendamento.service.ProfissionalService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profissionais")
public class ProfissionalController {
    private final ProfissionalService profissionalService;

    public ProfissionalController(ProfissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }

    @PostMapping
    public ProfissionalRespostaDTO cadastrarProfissional(@Valid @RequestBody ProfissionalDTO dto){
        return profissionalService.cadastrarProfissional(dto);
    }

    @GetMapping
    public List<ProfissionalRespostaDTO> listarProfissionais(){
        return profissionalService.listarProfissionais();
    }
}
