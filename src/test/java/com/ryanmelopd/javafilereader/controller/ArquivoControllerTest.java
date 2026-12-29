package com.ryanmelopd.javafilereader.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ArquivoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private MockMultipartFile arquivo(String nome, String conteudo) {
        return new MockMultipartFile("arquivo", nome, "text/plain",
                conteudo.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void devolveJsonAoEnviarTxt() throws Exception {
        mockMvc.perform(multipart("/api/arquivos")
                        .file(arquivo("dados.txt", "nome;idade\nRyan;19\nAna;31\n")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nomeArquivo").value("dados.txt"))
                .andExpect(jsonPath("$.totalRegistros").value(2))
                .andExpect(jsonPath("$.registros[0].nome").value("Ryan"))
                .andExpect(jsonPath("$.registros[1].idade").value("31"));
    }

    @Test
    void devolveJsonAoEnviarCsv() throws Exception {
        mockMvc.perform(multipart("/api/arquivos")
                        .file(arquivo("dados.csv", "nome,cidade\nRyan,\"Londrina, PR\"\n")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.registros[0].cidade").value("Londrina, PR"));
    }

    @Test
    void retorna400ParaFormatoNaoSuportado() throws Exception {
        mockMvc.perform(multipart("/api/arquivos")
                        .file(arquivo("dados.pdf", "x")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem")
                        .value("Formato não suportado. Envie um arquivo .txt ou .csv."));
    }

    @Test
    void retorna400ParaArquivoVazio() throws Exception {
        mockMvc.perform(multipart("/api/arquivos")
                        .file(arquivo("dados.txt", "")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("O arquivo está vazio."));
    }

    @Test
    void retorna400QuandoArquivoNaoEEnviado() throws Exception {
        mockMvc.perform(multipart("/api/arquivos"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("Envie o arquivo no campo 'arquivo'."));
    }
}