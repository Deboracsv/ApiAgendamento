package ApiAgendamento.service;

import ApiAgendamento.dto.ProfissionalDTO;
import ApiAgendamento.dto.ProfissionalRespostaDTO;
import ApiAgendamento.model.Especialidade;
import ApiAgendamento.model.Profissional;
import ApiAgendamento.repository.EspecialidadeRepository;
import ApiAgendamento.repository.ProfissionalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class ProfissionalService {
    private final ProfissionalRepository profissionalRepository;
    private final EspecialidadeRepository especialidadeRepository;

    public ProfissionalService(ProfissionalRepository profissionalRepository, EspecialidadeRepository especialidadeRepository) {
        this.profissionalRepository = profissionalRepository;
        this.especialidadeRepository = especialidadeRepository;
    }

    public ProfissionalRespostaDTO cadastrarProfissional(ProfissionalDTO dto){

        Especialidade especialidade = especialidadeRepository
                .findById(dto.getEspecialidadeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Especialidade não encontrada"));

        Profissional profissionalCadastro = new Profissional();
        profissionalCadastro.setNome(dto.getNome());
        profissionalCadastro.setTelefone(dto.getTelefone());
        profissionalCadastro.setAtivo(true);
        profissionalCadastro.setEspecialidade(especialidade);

        Profissional profissionalSalvo = profissionalRepository.save(profissionalCadastro);

        ProfissionalRespostaDTO respostaDTO = new ProfissionalRespostaDTO(profissionalSalvo.getId(), profissionalSalvo.getNome(), profissionalSalvo.getEspecialidade().getNome());

        return respostaDTO;

    }

    public List<ProfissionalRespostaDTO> listarProfissionais(){

        return profissionalRepository.findAll().stream().map(profissional -> new ProfissionalRespostaDTO(
                profissional.getId(), profissional.getNome(), profissional.getEspecialidade().getNome())).toList();

    }
}
