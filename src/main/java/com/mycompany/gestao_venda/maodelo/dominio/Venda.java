package com.mycompany.gestao_venda.maodelo.dominio;

import java.math.BigDecimal;

public class Venda {

    private Produto produto;
    private Integer quantidade;
    private BigDecimal total;
    private BigDecimal desconto;

    public Venda() {
    }

    public Venda(Produto produto, Integer quantidade, BigDecimal total, BigDecimal desconto) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.total = total;
        this.desconto = desconto;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }
}
