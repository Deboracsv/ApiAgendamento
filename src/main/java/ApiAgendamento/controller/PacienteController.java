package ApiAgendamento.controller;

import ApiAgendamento.dto.PacienteDTO;
import ApiAgendamento.dto.PacienteRespostaDTO;
import ApiAgendamento.model.Paciente;
import ApiAgendamento.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PacienteController {
    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping("/pacientes")
    public List<PacienteRespostaDTO> listarPacientes() {
        return pacienteService.listarPacientes();
    }

    @PostMapping("/pacientes")
    public ResponseEntity<PacienteRespostaDTO> cadastrar(@Valid  @RequestBody PacienteDTO pacienteDto) {
        return ResponseEntity.status(201).body(
                pacienteService.cadastrarPaciente(pacienteDto)
        );
    }

    @GetMapping("/pacientes/{id}")
    public PacienteRespostaDTO buscarPorId(@PathVariable Long id) {
        Paciente paciente = pacienteService.buscarPacienteId(id);
        PacienteRespostaDTO respostaDTO = new PacienteRespostaDTO(paciente.getId(), paciente.getNome(), paciente.getEmail());

        return respostaDTO;

    }

    @PutMapping("/pacientes/{id}")
    public PacienteRespostaDTO atualizarPaciente(
             @PathVariable Long id,
             @Valid @RequestBody PacienteDTO dadosAtualizados) {

        return pacienteService.atualizarPaciente(id, dadosAtualizados);
    }

    @DeleteMapping("/pacientes/{id}")
    public ResponseEntity<Void> excluirPaciente(@PathVariable Long id) {
        pacienteService.excluirPaciente(id);
        return ResponseEntity.noContent().build();
    }

}
