package br.com.tarefasfullstack.exception;

import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ApiExceptionHandler {
  @ExceptionHandler(RecursoNaoEncontradoException.class)
  ResponseEntity<ApiError> nf(RecursoNaoEncontradoException e) {
    return r(HttpStatus.NOT_FOUND, e.getMessage(), Map.of());
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  ResponseEntity<ApiError> conflitoDeDados() {
    return r(HttpStatus.CONFLICT, "Operação incompatível com os dados existentes", Map.of());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ApiError> val(MethodArgumentNotValidException e) {
    Map<String, String> c = new LinkedHashMap<>();
    e.getBindingResult().getFieldErrors().forEach(x -> c.put(x.getField(), x.getDefaultMessage()));
    return r(HttpStatus.BAD_REQUEST, "Dados inválidos", c);
  }

  @ExceptionHandler({
    HttpMessageNotReadableException.class,
    HandlerMethodValidationException.class,
    MethodArgumentTypeMismatchException.class,
    ConstraintViolationException.class
  })
  ResponseEntity<ApiError> fmt(Exception e) {
    return r(HttpStatus.BAD_REQUEST, "Formato de requisição inválido", Map.of());
  }

  private ResponseEntity<ApiError> r(HttpStatus s, String m, Map<String, String> c) {
    return ResponseEntity.status(s).body(new ApiError(LocalDateTime.now(), s.value(), m, c));
  }
}
