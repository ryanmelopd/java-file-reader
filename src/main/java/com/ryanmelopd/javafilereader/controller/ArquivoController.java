package com.ryanmelopd.javafilereader.controller;

import com.ryanmelopd.javafilereader.dto.ArquivoRespostaDto;
import com.ryanmelopd.javafilereader.service.ArquivoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/arquivos")
@RequiredArgsConstructor
public class ArquivoController {

    private final ArquivoService arquivoService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ArquivoRespostaDto enviar(@RequestParam("arquivo") MultipartFile arquivo) {
        return arquivoService.processar(arquivo);
    }
}