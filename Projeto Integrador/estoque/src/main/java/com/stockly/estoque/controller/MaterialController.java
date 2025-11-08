package com.stockly.estoque.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.stockly.estoque.entity.Material;
import com.stockly.estoque.repository.FornecedorRepository;
import com.stockly.estoque.repository.MaterialRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class MaterialController {
    
    @Autowired
    MaterialRepository repository;

    @Autowired
    FornecedorRepository fornecedorRepository;

    //CREATE
    @PostMapping("/material")
    public ResponseEntity<?> salvar(@RequestBody Material material) {

        if (material.getFornecedor() == null || material.getFornecedor().getIdFornecedor() == null) {
            return new ResponseEntity<>("O fornecedor é obrigatório.", HttpStatus.BAD_REQUEST);
        }
        if (!fornecedorRepository.existsById(material.getFornecedor().getIdFornecedor())) {
            return new ResponseEntity<>("Fornecedor não encontrado.", HttpStatus.BAD_REQUEST);
        }
        
        repository.save(material);
        return new ResponseEntity<>(material, HttpStatus.OK);
    }
    
    //READ GERAL
    @GetMapping("/material")
    public ResponseEntity<List<Material>> listar(){
        List<Material> lista = new ArrayList<>();
        repository.findAll().forEach(lista::add);
        
        if (lista.isEmpty()){
            return new ResponseEntity<>(lista, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    //READ POR ID
    @GetMapping("/material/{id}")
    public ResponseEntity<Material> buscarPorId(@PathVariable Long id) {
        Optional<Material> material = repository.findById(id);

        if (material.isPresent()) {
            return new ResponseEntity<>(material.get(), HttpStatus.OK);
        }
        
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //UPDATE
    @PutMapping("/material/{id}")
    public ResponseEntity<?> atualizar(
        @PathVariable Long id,
        @RequestBody Material material) {
            
         if (material.getFornecedor() == null || material.getFornecedor().getIdFornecedor() == null) {
            return new ResponseEntity<>("O fornecedor é obrigatório.", HttpStatus.BAD_REQUEST);
        }
        if (!fornecedorRepository.existsById(material.getFornecedor().getIdFornecedor())) {
            return new ResponseEntity<>("Fornecedor não encontrado.", HttpStatus.BAD_REQUEST);
        }

        Optional<Material> antigo = repository.findById(id);

        if(antigo.isPresent()) {
            Material novo = antigo.get();
            novo.setNome(material.getNome());
            novo.setDescricao(material.getDescricao());
            novo.setQtdEstoque(material.getQtdEstoque());
            novo.setPrecoUnit(material.getPrecoUnit());
            novo.setFornecedor(material.getFornecedor());

            repository.save(novo);
            return new ResponseEntity<>(novo, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    //DELETE
    @DeleteMapping("/material/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if (!repository.existsById(id)) {
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}