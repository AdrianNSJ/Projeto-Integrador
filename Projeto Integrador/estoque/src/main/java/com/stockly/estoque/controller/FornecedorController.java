package com.stockly.estoque.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.stockly.estoque.entity.Fornecedor;
import com.stockly.estoque.repository.FornecedorRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class FornecedorController {

    @Autowired
    FornecedorRepository repository;

    // CREATE
    @PostMapping("/fornecedor")
    public ResponseEntity<Fornecedor> salvar(@RequestBody Fornecedor fornecedor) {
        repository.save(fornecedor);
        return new ResponseEntity<>(fornecedor, HttpStatus.OK);
    }

    // READ GERAL
    @GetMapping("/fornecedor")
    public ResponseEntity<List<Fornecedor>> listar() {
        List<Fornecedor> lista = new ArrayList<>();
        repository.findAll().forEach(lista::add);

        if (lista.isEmpty()) {
            return new ResponseEntity<>(lista, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    // READ POR ID
    @GetMapping("/fornecedor/{id}")
    public ResponseEntity<Fornecedor> buscarPorId(@PathVariable Long id) {
        Optional<Fornecedor> fornecedor = repository.findById(id);

        if (fornecedor.isPresent()) {
            return new ResponseEntity<>(fornecedor.get(), HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // UPDATE
    @PutMapping("/fornecedor/{id}")
    public ResponseEntity<Fornecedor> atualizar(
            @PathVariable Long id,
            @RequestBody Fornecedor fornecedor) {

        Optional<Fornecedor> antigo = repository.findById(id);

        if (antigo.isPresent()) {
            Fornecedor novo = antigo.get();
            novo.setNomeFornecedor(fornecedor.getNomeFornecedor());
            novo.setTelefone(fornecedor.getTelefone());

            repository.save(novo);
            return new ResponseEntity<>(novo, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // DELETE
    @DeleteMapping("/fornecedor/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}