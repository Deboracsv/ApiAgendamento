package ApiAgendamento.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class AgendamentoDTO {
    @NotNull(message = "O paciente é obrigatório")
    private Long pacienteId;

    @NotNull(message = "O profissional é obrigatório")
    private Long profissionalId;

    @NotNull(message = "A data da consulta é obrigatória")
    private LocalDateTime dataConsulta;


    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public Long getProfissionalId() {
        return profissionalId;
    }

    public void setProfissionalId(Long profissionalId) {
        this.profissionalId = profissionalId;
    }

    public LocalDateTime getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDateTime dataConsulta) {
        this.dataConsulta = dataConsulta;
    }
}
