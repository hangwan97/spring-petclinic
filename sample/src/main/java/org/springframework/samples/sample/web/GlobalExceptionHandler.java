package org.springframework.samples.sample.web;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<?> handleNotFound(NotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
			"timestamp", Instant.now().toString(),
			"error", "Not Found",
			"message", ex.getMessage()
		));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
		Map<String, Object> body = Map.of(
			"timestamp", Instant.now().toString(),
			"error", "Validation Failed",
			"message", ex.getBindingResult().getFieldErrors().stream()
				.map(fe -> fe.getField() + ":" + fe.getDefaultMessage()).toList()
		);
		return ResponseEntity.badRequest().body(body);
	}
}
