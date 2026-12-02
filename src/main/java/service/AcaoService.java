package com.atividade.gestaoacoes.service;

import com.atividade.gestaoacoes.model.Acao;
import com.atividade.gestaoacoes.repository.AcaoRepository;
import com.atividade.gestaoacoes.repository.VendaRepository;
import com.atividade.gestaoacoes.model.Venda;
import com.atividade.gestaoacoes.strategy.CotacaoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class AcaoService {

    @Autowired
    private AcaoRepository acaoRepository;

    @Autowired
    private CotacaoStrategy cotacaoStrategy;

    @Autowired
    private VendaRepository vendaRepository;

    public Acao salvar(Acao acao) {
        validarCadastro(acao);

        if (acao.getPrecoMedio() == null || acao.getPrecoMedio() <= 0) {
            Double precoAtualDaApi = cotacaoStrategy.buscarCotacao(acao.getTicker());
            acao.setPrecoMedio(precoAtualDaApi);
        }
        acao.setPrecoMedio(arredondarPrecoMedio(acao.getPrecoMedio()));
        acao.setValorTotal(calcularValorTotal(acao.getQuantidade(), acao.getPrecoMedio()));

        return acaoRepository.save(acao);
    }

    /**
     * Cria uma nova posição ou soma a compra à posição do mesmo ticker.
     */
    public Acao cadastrarOuSomarCompra(Acao novaCompra) {
        validarCadastro(novaCompra);
        novaCompra.setTicker(novaCompra.getTicker().trim().toUpperCase());

        List<Acao> posicoesExistentes = acaoRepository.findByTickerAndCategoria(novaCompra.getTicker(), novaCompra.getCategoria());
        if (posicoesExistentes.isEmpty()) {
            return salvar(novaCompra);
        }

        Acao posicaoExistente = posicoesExistentes.get(0);
        double precoDaCompra = novaCompra.getPrecoMedio() == null || novaCompra.getPrecoMedio() <= 0
                ? cotacaoStrategy.buscarCotacao(novaCompra.getTicker())
                : novaCompra.getPrecoMedio();
        adicionarCompra(posicaoExistente, novaCompra.getQuantidade(), precoDaCompra);
        return acaoRepository.save(posicaoExistente);
    }

    private void validarCadastro(Acao acao) {
        if (acao.getTicker() == null || acao.getTicker().isBlank()) {
            throw new IllegalArgumentException("O ticker da ação é obrigatório.");
        }
        if (acao.getQuantidade() == null || acao.getQuantidade() <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
    }

    public Acao registrarOperacao(Long id, String tipo, Integer quantidade, Double preco) {
        Acao acao = acaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ação não encontrada."));

        if (quantidade == null || quantidade <= 0 || preco == null || preco <= 0) {
            throw new IllegalArgumentException("Quantidade e preço devem ser maiores que zero.");
        }

        String tipoNormalizado = tipo == null ? "" : tipo.trim().toUpperCase();
        int quantidadeAtual = acao.getQuantidade() == null ? 0 : acao.getQuantidade();
        BigDecimal precoMedioAtual = BigDecimal.valueOf(acao.getPrecoMedio() == null ? 0 : acao.getPrecoMedio());
        BigDecimal custoAtual = BigDecimal.valueOf(acao.getValorTotal() == null
                ? calcularValorTotal(quantidadeAtual, precoMedioAtual.doubleValue())
                : acao.getValorTotal());

        if ("COMPRA".equals(tipoNormalizado)) {
            adicionarCompra(acao, quantidade, preco);
        } else if ("VENDA".equals(tipoNormalizado)) {
            if (quantidade > quantidadeAtual) {
                throw new IllegalArgumentException("A quantidade vendida não pode ser maior que a posição atual.");
            }
            int novaQuantidade = quantidadeAtual - quantidade;
            double valorVenda = calcularValorTotal(quantidade, preco);
            acao.setQuantidade(novaQuantidade);
            acao.setValorTotal(calcularValorTotal(novaQuantidade, precoMedioAtual.doubleValue()));
            if (novaQuantidade == 0) {
                acao.setPrecoMedio(0d);
            }
            vendaRepository.save(new Venda(acao.getTicker(), quantidade, preco, valorVenda));
        } else {
            throw new IllegalArgumentException("Tipo de operação inválido. Use COMPRA ou VENDA.");
        }

        return acaoRepository.save(acao);
    }

    public List<Acao> listarTodas() {
        return acaoRepository.findAll();
    }

    public Acao buscarPorId(Long id) {
        return acaoRepository.findById(id).orElse(null);
    }

    public List<Acao> buscarPorCodigo(String ticker) {
        return acaoRepository.findByTicker(ticker);
    }

    public void deletar(Long id) {
        acaoRepository.deleteById(id);
    }

    private double calcularValorTotal(int quantidade, double precoMedio) {
        return BigDecimal.valueOf(precoMedio)
                .multiply(BigDecimal.valueOf(quantidade))
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private double arredondarPrecoMedio(double valor) {
        return BigDecimal.valueOf(valor)
                .setScale(4, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private void adicionarCompra(Acao acao, int quantidade, double preco) {
        int quantidadeAtual = acao.getQuantidade() == null ? 0 : acao.getQuantidade();
        BigDecimal custoAtual = BigDecimal.valueOf(acao.getValorTotal() == null
                ? calcularValorTotal(quantidadeAtual, acao.getPrecoMedio() == null ? 0 : acao.getPrecoMedio())
                : acao.getValorTotal());
        BigDecimal novoCustoTotal = custoAtual
                .add(BigDecimal.valueOf(preco).multiply(BigDecimal.valueOf(quantidade)));
        int novaQuantidade = quantidadeAtual + quantidade;
        acao.setQuantidade(novaQuantidade);
        acao.setPrecoMedio(novoCustoTotal.divide(BigDecimal.valueOf(novaQuantidade), 4, RoundingMode.HALF_UP).doubleValue());
        acao.setValorTotal(novoCustoTotal.setScale(2, RoundingMode.HALF_UP).doubleValue());
    }
}
