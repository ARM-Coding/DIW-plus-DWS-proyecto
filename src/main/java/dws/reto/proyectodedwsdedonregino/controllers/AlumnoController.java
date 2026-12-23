package dws.reto.proyectodedwsdedonregino.controllers;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import dws.reto.proyectodedwsdedonregino.dtos.LoginRequestDTO;
import dws.reto.proyectodedwsdedonregino.entities.Usuario;
import dws.reto.proyectodedwsdedonregino.services.implementations.UsuarioLoginServiceImplementation;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/")
public class AlumnoController {
	
	private UsuarioLoginServiceImplementation usuarioLoginService;
	
	public AlumnoController(UsuarioLoginServiceImplementation usuarioLoginService) {
		super();
		this.usuarioLoginService = usuarioLoginService;
	}

	@GetMapping("")
	public String mostrarLogin(Model model) {
		
		model.addAttribute("loginDto", new LoginRequestDTO());
		
		return "login";
		
	}
	
	@PostMapping("")
	public String procesarLogin(
	        @ModelAttribute("loginDto") LoginRequestDTO loginDto,
	        HttpSession session,
	        Model model) {
		
		Optional<Usuario> resultado =
			    usuarioLoginService.autenticar(loginDto);
		
		if (resultado.isEmpty()) {
		    model.addAttribute("error", "Credenciales incorrectas");
		    return "login";
		}
		
		Usuario usuario = resultado.get();
		session.setAttribute("usuario", usuario);

	    return "redirect:/cv/" + usuario.getId();
	}
	
}
