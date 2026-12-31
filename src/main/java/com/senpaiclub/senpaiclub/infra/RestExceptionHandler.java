package com.senpaiclub.senpaiclub.infra;

import com.senpaiclub.senpaiclub.exceptions.anime.AnimeJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.global.StatusInvalidoException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.usuario.EmailJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.usuario.SenhaTamanhoInvalidoException;
import com.senpaiclub.senpaiclub.exceptions.usuario.UsuarioNotFoundException;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.validation.FieldError;
import tools.jackson.databind.exc.InvalidFormatException;
import tools.jackson.databind.exc.ValueInstantiationException;

import java.util.*;

@RestControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(RestExceptionHandler.class);
    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, List<String>> errosPorCampo = new TreeMap<>();
        for (FieldError erro : ex.getBindingResult().getFieldErrors()) {
            errosPorCampo
                    .computeIfAbsent(erro.getField(), campo -> new ArrayList<>())
                    .add(erro.getDefaultMessage());
        }

        errosPorCampo.values().forEach(Collections::sort);
        RestValidationErrorMessage resposta = new RestValidationErrorMessage(status.value(), errosPorCampo);
        log.warn("Validação falhou: {}", errosPorCampo);
        return ResponseEntity.status(status).body(resposta);
    }

    @ExceptionHandler(AnimeNotFoundException.class)
    private ResponseEntity<RestErrorMessage> animeNotFoundException(AnimeNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        log.warn("Anime não encontrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(AnimeJaCadastradoException.class)
    private ResponseEntity<RestErrorMessage> AnimeJaCadastradoException(AnimeJaCadastradoException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        log.warn("Anime já cadastrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(UsuarioNotFoundException.class)
    private ResponseEntity<RestErrorMessage> usuarioNotFoundException(UsuarioNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        log.warn("Usuario não encontrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(EmailJaCadastradoException.class)
    private ResponseEntity<RestErrorMessage> emailJaCadastradoException(EmailJaCadastradoException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        log.warn("Email já cadastrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(MangaNotFoundException.class)
    private ResponseEntity<RestErrorMessage> mangaNotFoundException(MangaNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        log.warn("Manga não encontrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(MangaJaCadastradoException.class)
    private ResponseEntity<RestErrorMessage> mangaJaCadastradoException(MangaJaCadastradoException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        log.warn("Manga já cadastrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(TemaNotFoundException.class)
    private ResponseEntity<RestErrorMessage> temaNotFoundException(TemaNotFoundException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.NOT_FOUND.value(), exception.getMessage());
        log.warn("Tema não encontrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(threatResponse);
    }

    @ExceptionHandler(TemaJaCadastradoException.class)
    private ResponseEntity<RestErrorMessage> temaJaCadastradoException(TemaJaCadastradoException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), exception.getMessage());
        log.warn("Tema já cadastrado: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(StatusInvalidoException.class)
    private ResponseEntity<RestErrorMessage> statusInvalidoException(StatusInvalidoException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.BAD_REQUEST.value(), exception.getMessage());
        log.warn("Valor de status invalido: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(threatResponse);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Object> handleBadCredentials(BadCredentialsException exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.UNAUTHORIZED.value(), "E-mail ou senha inválidos");
        log.warn("Dados invalidos!: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(threatResponse);
    }

    @ExceptionHandler(SenhaTamanhoInvalidoException.class)
    private ResponseEntity<RestErrorMessage> senhaTamanhoInvalidoException(SenhaTamanhoInvalidoException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.BAD_REQUEST.value(), exception.getMessage());
        log.warn("Senha muito longa: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(threatResponse);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {

        String mensagem = "Corpo da requisição inválido";
        String campo = "desconhecido";
        Class<?> tipo = null;

        Throwable causa = ex.getCause();

        if (causa instanceof InvalidFormatException erro) {
            tipo = erro.getTargetType();
            var caminho = erro.getPath();
            if (!caminho.isEmpty()) {
                campo = caminho.get(caminho.size() - 1).getPropertyName();
            }
        } else if (causa instanceof ValueInstantiationException erro) {
            tipo = erro.getType().getRawClass();
            var caminho = erro.getPath();
            if (!caminho.isEmpty()) {
                campo = caminho.get(caminho.size() - 1).getPropertyName();
            }
        }
        if (tipo != null && tipo.isEnum()) {
            mensagem = "Valor inválido para o campo " + campo + ". Valores aceitos: " + Arrays.toString(tipo.getEnumConstants());
        }

        log.warn("Classe da causa: {}", causa == null ? "null" : causa.getClass().getName());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new RestErrorMessage(HttpStatus.BAD_REQUEST.value(), mensagem));
    }

    @Override
    protected ResponseEntity<Object> handleHandlerMethodValidationException(
            HandlerMethodValidationException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        String message = ex.getParameterValidationResults()
                .stream()
                .flatMap(result -> result.getResolvableErrors().stream())
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Parâmetro inválido");

        log.warn("Erro de validação: {}", message);

        return ResponseEntity.status(status)
                .body(new RestErrorMessage(status.value(), message));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    private ResponseEntity<RestErrorMessage> dataIntegrityViolationException(DataIntegrityViolationException exception){
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.CONFLICT.value(), "Não foi possível " +
                "Conflito de dados: já existe um registro com esses valores ou ele possui vínculos ativos.");
        log.warn("Violação de integridade de dados: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(threatResponse);
    }

    @ExceptionHandler(Exception.class)
    private ResponseEntity<RestErrorMessage> eventException(Exception exception) {
        RestErrorMessage threatResponse = new RestErrorMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Erro interno");
        log.error("Erro interno não tratado", exception);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(threatResponse);
    }

}
