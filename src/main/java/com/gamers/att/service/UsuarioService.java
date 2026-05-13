package com.gamers.att.service;

import com.gamers.att.entity.UsuarioGamer;
import com.gamers.att.repository.RepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

        @Autowired
        private RepositorioUsuario repositorioUsuario;

        public UsuarioGamer salvar(UsuarioGamer usuarioGamer) {
            return repositorioUsuario.save(usuarioGamer);
        }

        public List<UsuarioGamer> listarTodos() {
            return repositorioUsuario.findAll();
        }

        public UsuarioGamer buscarPorID(Long id) {
            return repositorioUsuario.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
        }

        public void excluir(Long id) {
            UsuarioGamer usuario = buscarPorID(id);
            repositorioUsuario.delete(usuario);
        }

        public UsuarioGamer atualizar(Long id, UsuarioGamer dadosAtualizados) {
            UsuarioGamer usuarioExistente = buscarPorID(id);
            usuarioExistente.setNickgame(dadosAtualizados.getNickgame());
            usuarioExistente.setJogoPreferido(dadosAtualizados.getJogoPreferido());
            usuarioExistente.setNivel(dadosAtualizados.getNivel());
            return repositorioUsuario.save(usuarioExistente);
        }
    }


