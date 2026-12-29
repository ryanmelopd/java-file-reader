package com.ryanmelopd.javafilereader.exception;

public class FormatoNaoSuportadoException extends RuntimeException {
    public FormatoNaoSuportadoException() {
        super("Formato não suportado. Envie um arquivo .txt ou .csv.");
    }
}
