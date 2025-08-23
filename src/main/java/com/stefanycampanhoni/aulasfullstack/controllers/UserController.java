package com.stefanycampanhoni.aulasfullstack.controllers;

import com.stefanycampanhoni.aulasfullstack.models.User;
import com.stefanycampanhoni.aulasfullstack.repositories.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/users")
@Tag(name = "Controller de Usuário", description = "Coleção de endpoints referente ao CRUD de usuário")
public class UserController {

    @Autowired
    private UserRepository repository;

    @GetMapping(path = "/{id}")
    @Operation(summary = "Pegar usuário por id", description = "Listará o usuário cadastrado com o ID especificado via URI")
    public ResponseEntity<User> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(path = "")
    @Operation(summary = "Pegar todos os usuários", description = "Listará todos os usuários cadastrados no sistema")
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    @Operation(summary = "Criar usuário", description = "Criará um usuário")
    public ResponseEntity<?> create(@RequestBody User user) {
        try {
            var savedUser = repository.save(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception err) {
            return ResponseEntity.badRequest().build();
        }
    }
}
