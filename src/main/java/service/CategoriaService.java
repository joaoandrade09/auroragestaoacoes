package com.atividade.gestaoacoes.service;

import com.atividade.gestaoacoes.model.Categoria;
import com.atividade.gestaoacoes.repository.CategoriaRepository;
import com.atividade.gestaoacoes.repository.AcaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    @Autowired
    private AcaoRepository acaoRepository;

    public List<Categoria> listarTodas() {
        return repository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }

    public void deletar(Long id) {
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada."));
        if (acaoRepository.existsByCategoria(categoria.getNome())) {
            throw new IllegalArgumentException("Esta categoria está sendo usada por uma ação e não pode ser excluída.");
        }
        repository.delete(categoria);
    }
}
