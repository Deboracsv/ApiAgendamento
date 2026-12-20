package ApiAgendamento.dto;

public class EspecialidadeRespostaDTO {
    private Long id;
    private String nome;

    public EspecialidadeRespostaDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
