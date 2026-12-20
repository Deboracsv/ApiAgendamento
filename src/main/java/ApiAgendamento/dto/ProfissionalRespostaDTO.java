package ApiAgendamento.dto;

public class ProfissionalRespostaDTO {
    private Long id;
    private String nome;
    private String nomeEspecialidade;


    public ProfissionalRespostaDTO(Long id, String nome, String nomeEspecialidade) {
        this.id = id;
        this.nome = nome;
        this.nomeEspecialidade = nomeEspecialidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeEspecialidade() {
        return nomeEspecialidade;
    }

    public void setNomeEspecialidade(String nomeEspecialidade) {
        this.nomeEspecialidade = nomeEspecialidade;
    }
}
