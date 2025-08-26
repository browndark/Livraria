package br.com.livraria.controller;

import br.com.livraria.model.Produto;

public class ProdutoController {
    private Produto[] produtos;

    public ProdutoController(int tamanho) {
        produtos = new Produto[tamanho];
    }

    public Produto[] getProdutos() {
        return produtos;
    }

    public void adicionarProduto(Produto p) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i] == null) {
                produtos[i] = p;
                return;
            }
        }
        System.out.println("Estoque cheio! Não é possível cadastrar mais produtos.");
    }

    public Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void listarProdutos() {
        for (Produto p : produtos) {
            if (p != null) {
                System.out.println(p);
            }
        }
    }

    public void atualizarQuantidade(int id, int delta) {
        Produto p = buscarPorId(id);
        if (p != null) {
            p.setQuantidade(p.getQuantidade() + delta);
            System.out.println("Quantidade atualizada: " + p);
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    public void relatorioBaixoEstoque() {
        for (Produto p : produtos) {
            if (p != null && p.getQuantidade() < p.getEstoqueMinimo()) {
                System.out.println("⚠ Baixo estoque: " + p);
            }
        }
    }
}
