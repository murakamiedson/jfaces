package br.jfaces.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.jfaces.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
