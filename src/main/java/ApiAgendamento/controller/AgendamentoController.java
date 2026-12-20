package ApiAgendamento.controller;

import ApiAgendamento.dto.AgendamentoDTO;
import ApiAgendamento.dto.AgendamentoRespostaDTO;
import ApiAgendamento.service.AgendamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {
    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @PostMapping
    public AgendamentoRespostaDTO cadastrarAgendamento(
            @Valid @RequestBody AgendamentoDTO dto) {
        return agendamentoService.cadastrarAgendamento(dto);
    }

    @GetMapping
    public List<AgendamentoRespostaDTO> listarAgendamentos() {
        return agendamentoService.listarAgendamentos();
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelarAgendamento(@PathVariable Long id) {
        agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.noContent().build();
    }

}
