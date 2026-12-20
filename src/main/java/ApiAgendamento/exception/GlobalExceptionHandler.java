package ApiAgendamento.exception;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarErrosValidacao(
            MethodArgumentNotValidException ex) {

        Map<String, String> erros = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(erro -> {
            erros.put(erro.getField(), erro.getDefaultMessage());
        });

        Map<String, Object> resposta = new HashMap<>();

        resposta.put("status", 400);
        resposta.put("erros", erros);

        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> tratarErrosStatus(
            ResponseStatusException ex) {

        Map<String, Object> resposta = new HashMap<>();

        resposta.put("status", ex.getStatusCode().value());
        resposta.put("mensagem", ex.getReason());

        return ResponseEntity.status(ex.getStatusCode()).body(resposta);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> tratarErroInterno(Exception ex) {

        Map<String, Object> resposta = new HashMap<>();

        resposta.put("status", 500);
        resposta.put("mensagem", "Ocorreu um erro interno no servidor");

        return ResponseEntity.internalServerError().body(resposta);
    }
}

