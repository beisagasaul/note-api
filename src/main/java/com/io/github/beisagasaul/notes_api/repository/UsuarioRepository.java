package com.io.github.beisagasaul.notes_api.repository;

import com.io.github.beisagasaul.notes_api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar por username
    Optional<Usuario> findByUsername(String username);

    // Buscar por correo
    Optional<Usuario> findByCorreo(String correo);

    // Comprobar si existe un username
    boolean existsByUsername(String username);

    // Comprobar si existe un correo
    boolean existsByCorreo(String correo);

    // Obtener usuarios por estado
    List<Usuario> findByEstado(Boolean estado);

    // Buscar usuarios por nombre
    List<Usuario> findByNombre(String nombre);

}
