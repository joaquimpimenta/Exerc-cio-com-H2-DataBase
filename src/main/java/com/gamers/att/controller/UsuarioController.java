package com.gamers.att.controller;

import com.gamers.att.entity.UsuarioGamer;
import com.gamers.att.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {


        @Autowired
        private UsuarioService usuarioService; // Removi o 'final'

        @GetMapping
        public List<UsuarioGamer> listar() {
            return usuarioService.listarTodos();
        }

        // Corrigido: PathVariable para pegar o ID da URL
        @GetMapping("/{id}")
        public ResponseEntity<UsuarioGamer> buscar(@PathVariable Long id) {
            return ResponseEntity.ok(usuarioService.buscarPorID(id));
        }

        @PostMapping("/cadastrar")
        public ResponseEntity<UsuarioGamer> salvar(@RequestBody UsuarioGamer usuario) {
            return ResponseEntity.ok(usuarioService.salvar(usuario));
        }

        @PutMapping("/atualizar/{id}")
        public ResponseEntity<UsuarioGamer> atualizar(@PathVariable Long id, @RequestBody UsuarioGamer usuario) {
            return ResponseEntity.ok(usuarioService.atualizar(id, usuario));
        }

        @DeleteMapping("/delete/{id}")
        public ResponseEntity<Void> excluir(@PathVariable Long id) {
            usuarioService.excluir(id);
            return ResponseEntity.noContent().build();
        }
    }

