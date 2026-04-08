package com.produtos.prova.controllers;

import com.produtos.prova.models.Produto;
import com.produtos.prova.services.ProdutoService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produto){
        return ResponseEntity.status(201).body(service.criarProduto(produto));
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listarAllProdutos(){
        return ResponseEntity.ok(service.listarProdutos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProduto(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable Long id, @RequestBody Produto produtoAtualizado){
        return ResponseEntity.ok(service.atualizarProduto(id,produtoAtualizado));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        service.deletarProdutoPorId(id);
        return ResponseEntity.noContent().build();
    }



}
