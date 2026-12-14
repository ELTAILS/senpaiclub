package com.senpaiclub.senpaiclub.infra;

import com.senpaiclub.senpaiclub.exceptions.anime.AnimeAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.usuario.EmailJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.usuario.UsuarioNotFoundException;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.stream.Collectors;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String mensagens = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        RestErrorMessage resposta = new RestErrorMessage(
                status.value(),
                mensagens
        );

        return ResponseEntity.status(status).body(resposta);
    }

    @ExceptionHandler(AnimeNotFoundException.class)
    private ResponseEntity<RestErrorMessage> AnimeNotFoundException(AnimeNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(UsuarioNotFoundException.class)
    private ResponseEntity<RestErrorMessage> UsuarioNotFoundException(UsuarioNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(AnimeAlreadyExistsException.class)
    private ResponseEntity<RestErrorMessage> AnimeAlreadyExistsException(AnimeAlreadyExistsException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(EmailJaCadastradoException.class)
    private ResponseEntity<RestErrorMessage> EmailJaCadastradoException(EmailJaCadastradoException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(MangaNotFoundException.class)
    private ResponseEntity<RestErrorMessage> MangaNotFoundException(MangaNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(MangaAlreadyExistsException.class)
    private ResponseEntity<RestErrorMessage> mangaAlreadyExistsException(MangaAlreadyExistsException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(TemaNotFoundException.class)
    private ResponseEntity<RestErrorMessage> temaNotFoundException(TemaNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(TemaJaCadastradoException.class)
    private ResponseEntity<RestErrorMessage> temaJaCadastradoException(TemaJaCadastradoException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(RuntimeException.class)
    private ResponseEntity<RestErrorMessage> eventRuntimeException(RuntimeException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(threatResponse);
    }

}
