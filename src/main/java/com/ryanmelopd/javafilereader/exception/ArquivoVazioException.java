package com.ryanmelopd.javafilereader.exception;

public class ArquivoVazioException extends RuntimeException {
    public ArquivoVazioException() {
        super("O arquivo está vazio.");
    }
}
