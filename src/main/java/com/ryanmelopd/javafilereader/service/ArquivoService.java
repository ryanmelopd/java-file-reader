package com.ryanmelopd.javafilereader.service;

import com.ryanmelopd.javafilereader.dto.ArquivoRespostaDto;
import com.ryanmelopd.javafilereader.exception.ArquivoInvalidoException;
import com.ryanmelopd.javafilereader.exception.ArquivoVazioException;
import com.ryanmelopd.javafilereader.model.Registro;
import com.ryanmelopd.javafilereader.model.enums.TipoArquivo;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class ArquivoService {

    public ArquivoRespostaDto processar(MultipartFile arquivo) {
        String nome = arquivo.getOriginalFilename();
        TipoArquivo tipo = TipoArquivo.porNome(nome);
        String conteudo = lerConteudo(arquivo);
        List<Registro> registros = interpretar(conteudo, tipo.delimitador(conteudo));

        return ArquivoRespostaDto.de(nome, registros);
    }

    private String lerConteudo(MultipartFile arquivo) {
        try {
            String conteudo = new String(arquivo.getBytes(), StandardCharsets.UTF_8);

            // Excel costuma colocar um caractere invisível (BOM) no início
            if (conteudo.startsWith("\uFEFF")) {
                conteudo = conteudo.substring(1);
            }
            if (conteudo.isBlank()) {
                throw new ArquivoVazioException();
            }
            return conteudo;
        } catch (IOException e) {
            throw new ArquivoInvalidoException("Não foi possível ler o arquivo.", e);
        }
    }

    private List<Registro> interpretar(String conteudo, char delimitador) {
        CSVFormat formato = CSVFormat.DEFAULT.builder()
                .setDelimiter(delimitador)
                .setHeader() // a primeira linha vira o cabeçalho
                .setSkipHeaderRecord(true)
                .setIgnoreSurroundingSpaces(true)
                .get();

        try (CSVParser parser = CSVParser.parse(new StringReader(conteudo), formato)) {
            List<Registro> registros = new ArrayList<>();
            for (CSVRecord linha : parser) {
                if (!linha.isConsistent()) {
                    throw new ArquivoInvalidoException("O registro " + linha.getRecordNumber() + " tem uma quantidade de valores diferente do cabeçalho.");
                }
                registros.add(new Registro(linha.toMap()));
            }
            return registros;
        } catch (IOException | UncheckedIOException | IllegalArgumentException e) {
            throw new ArquivoInvalidoException("Não foi possível interpretar o arquivo.", e);
        }
    }
}