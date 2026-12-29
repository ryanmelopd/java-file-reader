package com.ryanmelopd.javafilereader.dto;

import com.ryanmelopd.javafilereader.model.Registro;

import java.util.List;
import java.util.Map;

public record ArquivoRespostaDto(
        String nomeArquivo,
        int totalRegistros,
        List<Map<String, String>> registros
) {
    public static ArquivoRespostaDto de(String nomeArquivo, List<Registro> registros) {
        return new ArquivoRespostaDto(
                nomeArquivo,
                registros.size(),
                registros.stream()
                        .map(Registro::getCampos)
                        .toList());
    }
}
