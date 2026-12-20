package ApiAgendamento.repository;

import ApiAgendamento.model.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialidadeRepository extends JpaRepository <Especialidade, Long> {
}
