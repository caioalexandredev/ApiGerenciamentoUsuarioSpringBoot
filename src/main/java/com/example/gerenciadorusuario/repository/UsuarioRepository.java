package com.example.gerenciadorusuario.repository;

import com.example.gerenciadorusuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}