package br.jfaces.bean;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Component;

import br.jfaces.model.Usuario;
import br.jfaces.service.UsuarioService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

@SuppressWarnings("serial")
@Component
@ViewScoped
@Getter
@Setter
@Log
public class ManterUsuarioBean implements Serializable {

	private final UsuarioService usuarioService;
	private Usuario usuario;
	private List<Usuario> usuarios;
	
	@Inject
	public ManterUsuarioBean(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@PostConstruct
	private void iniciar() {
		limpar();	//inicializa objeto
		carregar();	//carrega colecao de objetos
	}	

	public String salvar() {
		log.info("salvar id = " + usuario.getId());
		
		usuarioService.salvar(usuario);
		limpar();
		usuarios = usuarioService.getUsuarios();
		
		mensagem(usuario.getId() == null ? "Usuário cadastrado com sucesso." : "Usuário atualizado com sucesso.");
		return "manter-usuario?faces-redirect=true";
	}	

	public void excluir() {
		usuarioService.excluir(usuario);
		
		log.info("excluir id = " + usuario.getId());
		
		usuarios = usuarioService.getUsuarios();
				
		FacesContext.getCurrentInstance().addMessage(null,
				new FacesMessage(FacesMessage.SEVERITY_INFO, "Usuário excluído.", null));
	}

	private void mensagem(String texto) {
		FacesContext ctx = FacesContext.getCurrentInstance();
		ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, texto, null));
		ctx.getExternalContext().getFlash().setKeepMessages(true);
	}
	
	public void limpar() {
		this.usuario = new Usuario();
	}
	private void carregar() {
		this.usuarios = usuarioService.getUsuarios();
	}
}