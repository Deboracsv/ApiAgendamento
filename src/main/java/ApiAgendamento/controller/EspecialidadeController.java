package ApiAgendamento.controller;


import ApiAgendamento.dto.EspecialidadeDTO;
import ApiAgendamento.dto.EspecialidadeRespostaDTO;
import ApiAgendamento.model.Especialidade;
import ApiAgendamento.service.EspecialidadeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/especialidades")
public class EspecialidadeController {
    private final EspecialidadeService especialidadeService;

    public EspecialidadeController(EspecialidadeService especialidadeService) {
        this.especialidadeService = especialidadeService;
    }

    @PostMapping
    public EspecialidadeRespostaDTO cadastrarEspecialidade(@Valid @RequestBody EspecialidadeDTO dto){
        return especialidadeService.cadastrarEspecialidade(dto);
    }

    @GetMapping
    public List<Especialidade> listarEspecialidades(){
        return especialidadeService.listarEspecialidades();
    }
}
