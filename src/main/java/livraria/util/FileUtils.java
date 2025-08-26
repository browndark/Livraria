package br.com.livraria.util;

import br.com.livraria.model.Produto;

import java.io.*;
import java.util.Scanner;

public class FileUtils {

    public static void carregarProdutos(String caminho, Produto[] produtos) {
        try (Scanner scanner = new Scanner(new File(caminho))) {
            int index = 0;
            while (scanner.hasNextLine() && index < produtos.length) {
                String linha = scanner.nextLine();
                try {
                    String[] campos = linha.split(";");
                    int id = Integer.parseInt(campos[0]);
                    String nome = campos[1];
                    double preco = Double.parseDouble(campos[2]);
                    int quantidade = Integer.parseInt(campos[3]);
                    int estoqueMinimo = Integer.parseInt(campos[4]);

                    produtos[index++] = new Produto(id, nome, preco, quantidade, estoqueMinimo);
                } catch (Exception e) {
                    System.out.println("Linha inválida ignorada: " + linha);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void salvarProdutos(String caminho, Produto[] produtos) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(caminho))) {
            for (Produto p : produtos) {
                if (p != null) {
                    writer.println(p.toCSV());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}
