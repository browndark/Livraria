package br.com.livraria.model;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private int quantidade;
    private int estoqueMinimo;

    public Produto(int id, String nome, double preco, int quantidade, int estoqueMinimo) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
    }

    public Produto() {
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public int getEstoqueMinimo() { return estoqueMinimo; }
    public void setEstoqueMinimo(int estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }

    @Override
    public String toString() {
        return id + " - " + nome + " | Preço: R$" + preco + " | Qtde: " + quantidade +
                " | Mínimo: " + estoqueMinimo;
    }

    public String toCSV() {
        return id + ";" + nome + ";" + preco + ";" + quantidade + ";" + estoqueMinimo;
    }
}
