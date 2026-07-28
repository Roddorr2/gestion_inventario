package com.upn.inv.repository;

import com.upn.inv.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    @Query("SELECT u FROM Usuario u WHERE u.username = :username")
    Optional<Usuario> buscarPorUsername(@Param("username") String username);

    @Query("SELECT u FROM Usuario u WHERE u.username = :username AND u.password = :password")
    Optional<Usuario> buscarPorUsernameYPassword(@Param("username") String username, @Param("password") String password);
}
