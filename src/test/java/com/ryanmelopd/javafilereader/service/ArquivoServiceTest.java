package com.ryanmelopd.javafilereader.service;

import com.ryanmelopd.javafilereader.exception.ArquivoInvalidoException;
import com.ryanmelopd.javafilereader.exception.ArquivoVazioException;
import com.ryanmelopd.javafilereader.exception.FormatoNaoSuportadoException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArquivoServiceTest {

    private final ArquivoService service = new ArquivoService();

    private MockMultipartFile arquivo(String nome, String conteudo) {
        return new MockMultipartFile("arquivo", nome, "text/plain",
                conteudo.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void leTxt() {
        var resposta = service.processar(arquivo("a.txt", "nome;idade\nRyan;19\n"));
        assertEquals("Ryan", resposta.registros().getFirst().get("nome"));
    }

    @Test
    void leCsvComVirgulaEntreAspas() {
        var resposta = service.processar(arquivo("a.csv", "nome,cidade\nRyan,\"Londrina, PR\"\n"));
        assertEquals("Londrina, PR", resposta.registros().getFirst().get("cidade"));
    }

    @Test
    void rejeitaColunaFaltando() {
        assertThrows(ArquivoInvalidoException.class,
                () -> service.processar(arquivo("a.txt", "nome;idade\nRyan\n")));
    }

    @Test
    void rejeitaArquivoVazio() {
        assertThrows(ArquivoVazioException.class,
                () -> service.processar(arquivo("a.txt", "")));
    }

    @Test
    void rejeitaFormatoDesconhecido() {
        assertThrows(FormatoNaoSuportadoException.class,
                () -> service.processar(arquivo("a.pdf", "x")));
    }
}