package com.ryanmelopd.javafilereader.model.enums;

import com.ryanmelopd.javafilereader.exception.FormatoNaoSuportadoException;

import java.util.Locale;

public enum TipoArquivo {
    TXT,
    CSV;

    public static TipoArquivo porNome(String nome) {
        String minusculo = nome == null ? "" : nome.toLowerCase(Locale.ROOT);

        if (minusculo.endsWith(".txt")) {
            return TXT;
        }
        if (minusculo.endsWith(".csv")) {
            return CSV;
        }
        throw new FormatoNaoSuportadoException();
    }

    public char delimitador(String conteudo) {
        if (this == TXT) {
            return ';';
        }
        String cabecalho = conteudo.lines().findFirst().orElse("");
        return cabecalho.contains(";") ? ';' : ',';
    }
}