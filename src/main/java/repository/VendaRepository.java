package com.atividade.gestaoacoes.repository;

import com.atividade.gestaoacoes.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface VendaRepository extends JpaRepository<Venda, Long> {
    @Query("select coalesce(sum(v.valorTotal), 0) from Venda v")
    Double totalVendido();
    List<Venda> findAllByOrderByRealizadaEmDesc();
}
