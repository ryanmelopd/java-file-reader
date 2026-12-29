package com.ryanmelopd.javafilereader.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ArquivoInvalidoException.class)
    public ResponseEntity<ErroRespostaDTO> arquivoInvalido(ArquivoInvalidoException e) {
        return erro(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(MissingServletRequestPartException.class)
    public ResponseEntity<ErroRespostaDTO> arquivoAusente(MissingServletRequestPartException e) {
        return erro(HttpStatus.BAD_REQUEST, "Envie o arquivo no campo 'arquivo'.");
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ErroRespostaDTO> arquivoGrande(MaxUploadSizeExceededException e) {
        return erro(HttpStatus.CONTENT_TOO_LARGE, "O arquivo passa do limite de 2 MB.");
    }

    private ResponseEntity<ErroRespostaDTO> erro(HttpStatus status, String mensagem) {
        return ResponseEntity.status(status).body(new ErroRespostaDTO(status.value(), mensagem));
    }
}
