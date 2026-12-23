package dws.reto.proyectodedwsdedonregino.services.implementations;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dws.reto.proyectodedwsdedonregino.dtos.LoginRequestDTO;
import dws.reto.proyectodedwsdedonregino.entities.Usuario;
import dws.reto.proyectodedwsdedonregino.repository.UsuarioRepository;

@Service
public class UsuarioLoginServiceImplementation {
	
	private UsuarioRepository usuarioRepository;

	public UsuarioLoginServiceImplementation(UsuarioRepository usuarioRepository) {
		super();
		this.usuarioRepository = usuarioRepository;
	}

	@Transactional(readOnly = true)
	public Optional<Usuario> autenticar(LoginRequestDTO loginDto) {
		
		Optional<Usuario> found = usuarioRepository.findByEmail(loginDto.getEmail()).
				filter(usuario -> usuario.getPassword().equals(loginDto.getPassword()));
		
		return found;
		
	}
	
}
