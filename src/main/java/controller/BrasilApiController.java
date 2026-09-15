package com.atividade.gestaoacoes.controller;

import com.atividade.gestaoacoes.dto.BrasilApiResponseDTO;
import com.atividade.gestaoacoes.service.BrasilApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cnpj")
@CrossOrigin(origins = "*")
public class BrasilApiController {

    @Autowired
    private BrasilApiService service;

    @GetMapping("/{cnpj}")
    public ResponseEntity<BrasilApiResponseDTO> buscarPorCnpj(@PathVariable String cnpj) {
        BrasilApiResponseDTO empresa = service.buscarCnpj(cnpj);

        if (empresa != null) {
            return ResponseEntity.ok(empresa);
        }

        return ResponseEntity.notFound().build();
    }
}
