package ApiAgendamento.service;

import ApiAgendamento.dto.PacienteDTO;
import ApiAgendamento.dto.PacienteRespostaDTO;
import ApiAgendamento.model.Paciente;
import ApiAgendamento.repository.PacienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public PacienteRespostaDTO cadastrarPaciente(PacienteDTO pacienteDto){
        Paciente pacienteCadastro = new Paciente();
        pacienteCadastro.setNome(pacienteDto.getNome());
        pacienteCadastro.setEmail(pacienteDto.getEmail());
        pacienteCadastro.setTelefone(pacienteDto.getTelefone());
        pacienteCadastro.setAtivo(true);

        Paciente pacienteSalvo = pacienteRepository.save(pacienteCadastro);

        PacienteRespostaDTO respostaDTO = new PacienteRespostaDTO(pacienteSalvo.getId(), pacienteSalvo.getNome(), pacienteSalvo.getEmail());
        return respostaDTO;
    }


    public List<PacienteRespostaDTO> listarPacientes(){
        return pacienteRepository.findAll().stream().map(paciente -> new  PacienteRespostaDTO(paciente.getId(), paciente.getNome(),
                paciente.getEmail())).toList();
    }

    public Paciente buscarPacienteId(Long id){
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Paciente não encontrado"
                ));
    }

    public PacienteRespostaDTO atualizarPaciente(Long id, PacienteDTO dadosAtualizados){
        Paciente paciente = buscarPacienteId(id);

        paciente.setTelefone(dadosAtualizados.getTelefone());
        paciente.setEmail(dadosAtualizados.getEmail());
        paciente.setNome(dadosAtualizados.getNome());

        Paciente pacienteSalvo = pacienteRepository.save(paciente);

        return new PacienteRespostaDTO(
                pacienteSalvo.getId(),
                pacienteSalvo.getNome(),
                pacienteSalvo.getEmail()
        );
    }
    public void excluirPaciente(Long id) {
        buscarPacienteId(id);
        pacienteRepository.deleteById(id);
    }
}
