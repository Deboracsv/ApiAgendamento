package ApiAgendamento.service;

import ApiAgendamento.dto.AgendamentoDTO;
import ApiAgendamento.dto.AgendamentoRespostaDTO;
import ApiAgendamento.model.Agendamento;
import ApiAgendamento.model.Paciente;
import ApiAgendamento.model.Profissional;
import ApiAgendamento.repository.AgendamentoRepository;
import ApiAgendamento.repository.PacienteRepository;
import ApiAgendamento.repository.ProfissionalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendamentoService {
    private final AgendamentoRepository agendamentoRepository;
    private final PacienteRepository pacienteRepository;
    private final ProfissionalRepository profissionalRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, PacienteRepository pacienteRepository, ProfissionalRepository profissionalRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.pacienteRepository = pacienteRepository;
        this.profissionalRepository = profissionalRepository;
    }

    public AgendamentoRespostaDTO cadastrarAgendamento(AgendamentoDTO dto) {
        if (dto.getDataConsulta().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível agendar uma consulta no passado"
            );
        }
        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Paciente não encontrado"));

        Profissional profissional = profissionalRepository.findById(dto.getProfissionalId()).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Profissional não encontrado"
        ));

        if (agendamentoRepository.existsByProfissionalIdAndDataConsultaAndStatus(
                profissional.getId(),
                dto.getDataConsulta(),
                "AGENDADO")) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este profissional já possui um agendamento neste horário"
            );
        }

        Agendamento agendamento = new Agendamento();

        agendamento.setPaciente(paciente);
        agendamento.setProfissional(profissional);
        agendamento.setDataConsulta(dto.getDataConsulta());
        agendamento.setStatus("AGENDADO");
        Agendamento agendamentoSalvo = agendamentoRepository.save(agendamento);

        AgendamentoRespostaDTO agendamentoRespostaDTO = new AgendamentoRespostaDTO(agendamentoSalvo.getId(), agendamentoSalvo.getPaciente().getNome(),
                agendamentoSalvo.getProfissional().getNome(), agendamentoSalvo.getDataConsulta(), agendamentoSalvo.getStatus());


        return agendamentoRespostaDTO;
    }

    public List<AgendamentoRespostaDTO> listarAgendamentos() {

        return agendamentoRepository.findAll()
                .stream()
                .map(agendamento -> new AgendamentoRespostaDTO(
                        agendamento.getId(),
                        agendamento.getPaciente().getNome(),
                        agendamento.getProfissional().getNome(),
                        agendamento.getDataConsulta(),
                        agendamento.getStatus()
                ))
                .toList();
    }

    public void cancelarAgendamento(Long id) {

        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Agendamento não encontrado"
                ));
        agendamento.setStatus("CANCELADO");
        agendamentoRepository.save(agendamento);

    }


}
