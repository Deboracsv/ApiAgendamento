package ApiAgendamento.repository;

import ApiAgendamento.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AgendamentoRepository  extends JpaRepository<Agendamento, Long> {
    boolean existsByProfissionalIdAndDataConsultaAndStatus(
            Long profissionalId,
            LocalDateTime dataConsulta,
            String status
    );
}
