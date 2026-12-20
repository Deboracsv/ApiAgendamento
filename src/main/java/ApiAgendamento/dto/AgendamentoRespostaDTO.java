package ApiAgendamento.dto;

import java.time.LocalDateTime;

public class AgendamentoRespostaDTO {
    private Long id;
    private String nomePaciente;
    private String nomeProfissional;
    private LocalDateTime dataConsulta;
    private String status;

    public AgendamentoRespostaDTO(Long id, String nomePaciente, String nomeProfissional, LocalDateTime dataConsulta, String status) {
        this.id = id;
        this.nomePaciente = nomePaciente;
        this.nomeProfissional = nomeProfissional;
        this.dataConsulta = dataConsulta;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getNomeProfissional() {
        return nomeProfissional;
    }

    public void setNomeProfissional(String nomeProfissional) {
        this.nomeProfissional = nomeProfissional;
    }

    public LocalDateTime getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDateTime dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
