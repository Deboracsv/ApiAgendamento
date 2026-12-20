package ApiAgendamento.dto;

public class LoginRespostaDTO {
    private String token;

    public LoginRespostaDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
