package com.atividade.gestaoacoes.controller;

import com.atividade.gestaoacoes.dto.ViaCepResponseDTO;
import com.atividade.gestaoacoes.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cep")
@CrossOrigin(origins = "*")
public class ViaCepController {

    @Autowired
    private ViaCepService viaCepService;

    @GetMapping("/{cep}")
    public ResponseEntity<ViaCepResponseDTO> buscarPorCep(@PathVariable String cep) {
        ViaCepResponseDTO endereco = viaCepService.buscarEndereco(cep);

        if (endereco != null) {
            return ResponseEntity.ok(endereco);
        }

        return ResponseEntity.notFound().build();
    }
}
