package co.com.datacom.infrastructure.entryPoint.web.config;

import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class ResponseFactory {
    public static <T> ResponseEntity<ResponseDTO<?>> http200(String message, T data) {
        return sucess(HttpStatus.OK, message, data);
    }

    public static <T> ResponseEntity<ResponseDTO<?>> http201(String message, T data) {
        return sucess(HttpStatus.CREATED, message, data);
    }

    public static <T> ResponseEntity<ResponseDTO<?>> http400(String message, List<ResponseErrorDTO> data) {
        return error(400, message, data);
    }

    public static <T> ResponseEntity<ResponseDTO<?>> http500(String message, List<ResponseErrorDTO> data) {
        return error(500, message, data);
    }

    private static <T> ResponseEntity<ResponseDTO<?>> sucess(HttpStatus code, String message, T data) {
        return new ResponseEntity<>(ResponseDTO.builder()
                .id(LocalDateTime.now().toString())
                .status(code.value())
                .message(message)
                .results(data)
                .errors(Collections.emptyList())
                .build(), code );
    }

    private static <T> ResponseEntity<ResponseDTO<?>> error(int code, String message, List<ResponseErrorDTO> data) {
        return new ResponseEntity<>(ResponseDTO.builder()
                .id(LocalDateTime.now().toString())
                .status(code)
                .message(message)
                .errors(data)
                .build(), HttpStatus.valueOf(code));
    }
}
