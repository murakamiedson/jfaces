package br.jfaces.service;



import java.util.List;

import org.springframework.stereotype.Service;

import br.jfaces.model.Usuario;
import br.jfaces.repository.UsuarioRepository;
import jakarta.inject.Inject;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	@Inject
	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public Usuario salvar(Usuario usuario) {		
		return usuarioRepository.save(usuario);
	}
	
	public Usuario buscarPorId(Long id) {
		return usuarioRepository.findById(id).orElseThrow();
	}

	public void excluir(Usuario usuario) {
		usuarioRepository.delete(usuario);
	}

	public List<Usuario> getUsuarios() {
		return usuarioRepository.findAll();
	}

}
