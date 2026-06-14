package com.example.produtos_api;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private static List<Produto> produtos = new ArrayList<>();

    static {
        produtos.add(new Produto(1, "Notebook", 3500.0));
        produtos.add(new Produto(2, "Mouse", 100.0));
        produtos.add(new Produto(3, "Teclado", 200.0));
    }

    @GetMapping
    public List<Produto> listarProdutos() {
        return produtos;
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Integer id) {
        for (Produto produto : produtos) {
            if (produto.getId().equals(id)) {
                return produto;
            }
        }
        return null;
    }

    @PostMapping
    public Produto adicionarProduto(@RequestBody Produto produto) {
        produtos.add(produto);
        return produto;
    }

    @PatchMapping("/{id}")
    public Produto atualizarProduto(
            @PathVariable Integer id,
            @RequestBody Produto produtoAtualizado) {

        for (Produto produto : produtos) {
            if (produto.getId().equals(id)) {

                if (produtoAtualizado.getNome() != null) {
                    produto.setNome(produtoAtualizado.getNome());
                }

                if (produtoAtualizado.getPreco() != null) {
                    produto.setPreco(produtoAtualizado.getPreco());
                }

                return produto;
            }
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String removerProduto(@PathVariable Integer id) {

        Produto produtoRemover = null;

        for (Produto produto : produtos) {
            if (produto.getId().equals(id)) {
                produtoRemover = produto;
                break;
            }
        }

        if (produtoRemover != null) {
            produtos.remove(produtoRemover);
            return "Produto removido com sucesso!";
        }

        return "Produto não encontrado!";
    }
}