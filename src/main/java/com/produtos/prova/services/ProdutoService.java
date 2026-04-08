package com.produtos.prova.services;

import com.produtos.prova.models.Produto;
import com.produtos.prova.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.HttpStatusCodeException;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository rep;

    public Produto criarProduto(Produto produto){
        return rep.save(produto);
    }

    public List<Produto> listarProdutos(){
        return rep.findAll();
    }

    public Produto buscarPorId(Long id) {
        return rep.findById(id).orElseThrow(() -> new HttpServerErrorException(HttpStatus.NOT_FOUND));
    }

    public Produto atualizarProduto(Long id, Produto produtoAlterado){
        Produto produto = rep.findById(id).orElseThrow(() -> new HttpServerErrorException(HttpStatus.NOT_FOUND));;
        produto.setDescricao(produtoAlterado.getDescricao());
        produto.setNome(produtoAlterado.getNome());
        produto.setPreco(produtoAlterado.getPreco());
        produto.setStatus(produtoAlterado.getStatus());

        return rep.save(produto);
    }

    public void deletarProdutoPorId(Long id){
        rep.findById(id).orElseThrow(() -> new HttpServerErrorException(HttpStatus.NOT_FOUND));
        rep.deleteById(id);
    }




}
