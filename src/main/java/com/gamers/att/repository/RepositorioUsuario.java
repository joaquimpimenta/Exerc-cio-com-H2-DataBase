package com.gamers.att.repository;

import com.gamers.att.entity.UsuarioGamer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositorioUsuario extends JpaRepository<UsuarioGamer, Long> {
}
