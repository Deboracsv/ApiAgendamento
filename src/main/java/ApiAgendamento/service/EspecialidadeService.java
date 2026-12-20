package ApiAgendamento.service;

import ApiAgendamento.dto.EspecialidadeDTO;
import ApiAgendamento.dto.EspecialidadeRespostaDTO;
import ApiAgendamento.model.Especialidade;
import ApiAgendamento.repository.EspecialidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadeService {
    private final EspecialidadeRepository especialidadeRepository;

    public EspecialidadeService(EspecialidadeRepository especialidadeRepository) {
        this.especialidadeRepository = especialidadeRepository;
    }

    public EspecialidadeRespostaDTO cadastrarEspecialidade(EspecialidadeDTO dto){
        Especialidade especialidade = new Especialidade();

        especialidade.setNome(dto.getNome());

        Especialidade especialidadeSalva = especialidadeRepository.save(especialidade);

        EspecialidadeRespostaDTO respostaDTO = new EspecialidadeRespostaDTO(especialidadeSalva.getId(), especialidadeSalva.getNome());
        return respostaDTO;
    }

    public List <Especialidade> listarEspecialidades(){
        return especialidadeRepository.findAll();
    }

}
