package com.cami.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cami.modelos.Usuario;

@Repository
public interface RepositorioUsuarios
        extends CrudRepository<Usuario, Long> {

    Usuario findByNombreUsuario(String nombreUsuario);

    boolean existsByNombreUsuario(String nombreUsuario);
}