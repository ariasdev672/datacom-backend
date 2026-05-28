package co.com.datacom.infrastructure.entryPoint.web.config;

import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseErrorDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ResponseWriter {
    public <T> ResponseEntity<ResponseDTO<T>> http200(String message, T data) {
        return (ResponseEntity<ResponseDTO<T>>) (ResponseEntity<?>) ResponseFactory.http200(message, data);
    }

    public ResponseEntity<ResponseDTO<?>> http400(String message, List<ResponseErrorDTO> data) {
        List<ResponseErrorDTO> translatedList = generateTranslationForErrors(data);
        return ResponseFactory.http400(message, translatedList);
    }

    public ResponseEntity<ResponseDTO<?>> http500(String message, List<ResponseErrorDTO> data) {
        List<ResponseErrorDTO> translatedList = generateTranslationForErrors(data);
        var messages = message.split("#");
        return ResponseFactory.http500(messages[0] +  ((messages.length > 1) ? messages[1] : ""), translatedList);
    }

    public ResponseEntity<ResponseDTO<?>> http409(String message) {
        return ResponseEntity.status(409).body(ResponseDTO.builder()
                .id(java.time.LocalDateTime.now().toString())
                .status(409)
                .message(message)
                .results(null)
                .errors(java.util.Collections.emptyList())
                .build());
    }

    private List<ResponseErrorDTO> generateTranslationForErrors(List<ResponseErrorDTO> errors) {
        return errors.stream()
                .map(error -> new ResponseErrorDTO(error.getCode(), error.getMessage())
                ).toList();
    }
}
