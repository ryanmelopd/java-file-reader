package com.ryanmelopd.javafilereader.exception;

public class ArquivoVazioException extends ArquivoInvalidoException {
    public ArquivoVazioException() {
        super("O arquivo está vazio.");
    }
}