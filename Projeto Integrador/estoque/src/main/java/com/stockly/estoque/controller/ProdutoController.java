package com.stockly.estoque.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.stockly.estoque.entity.Produto;
import com.stockly.estoque.repository.MaterialRepository;
import com.stockly.estoque.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class ProdutoController {
    
    @Autowired
    ProdutoRepository repository;

    @Autowired
    MaterialRepository materialRepository;

    //CREATE
    @PostMapping("/produto")
    public ResponseEntity<?> salvar(@RequestBody Produto produto) {

        if (produto.getMaterial() == null || produto.getMaterial().getIdMaterial() == null) {
            return new ResponseEntity<>("O material é obrigatório.", HttpStatus.BAD_REQUEST);
        }
        if (!materialRepository.existsById(produto.getMaterial().getIdMaterial())) {
            return new ResponseEntity<>("Material não encontrado.", HttpStatus.BAD_REQUEST);
        }

        repository.save(produto);
        return new ResponseEntity<>(produto, HttpStatus.OK);
    }
    
    //READ GERAL
    @GetMapping("/produto")
    public ResponseEntity<List<Produto>> listar(){
        List<Produto> lista = new ArrayList<>();
        repository.findAll().forEach(lista::add);
        
        if (lista.isEmpty()){
            return new ResponseEntity<>(lista, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    //READ POR ID
    @GetMapping("/produto/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Optional<Produto> produto = repository.findById(id);

        if (produto.isPresent()) {
            return new ResponseEntity<>(produto.get(), HttpStatus.OK);
        }
        
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //UPDATE
    @PutMapping("/produto/{id}")
    public ResponseEntity<?> atualizar(
        @PathVariable Long id,
        @RequestBody Produto produto) {

        if (produto.getMaterial() == null || produto.getMaterial().getIdMaterial() == null) {
            return new ResponseEntity<>("O material é obrigatório.", HttpStatus.BAD_REQUEST);
        }
        if (!materialRepository.existsById(produto.getMaterial().getIdMaterial())) {
            return new ResponseEntity<>("Material não encontrado.", HttpStatus.BAD_REQUEST);
        }
            
        Optional<Produto> antigo = repository.findById(id);

        if(antigo.isPresent()) {
            Produto novo = antigo.get();
            novo.setNome(produto.getNome());
            novo.setCor(produto.getCor());
            novo.setTamanho(produto.getTamanho());
            novo.setPreco(produto.getPreco());
            novo.setQtdEstoque(produto.getQtdEstoque());
            novo.setMaterial(produto.getMaterial());

            repository.save(novo);
            return new ResponseEntity<>(novo, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    //DELETE
    @DeleteMapping("/produto/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if (!repository.existsById(id)) {
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}