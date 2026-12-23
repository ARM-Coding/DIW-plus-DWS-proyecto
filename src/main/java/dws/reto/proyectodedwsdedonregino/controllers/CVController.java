package dws.reto.proyectodedwsdedonregino.controllers;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import dws.reto.proyectodedwsdedonregino.dtos.CVCompletoRequestDTO;
import dws.reto.proyectodedwsdedonregino.dtos.CVCompletoResponseDTO;
import dws.reto.proyectodedwsdedonregino.entities.Usuario;
import dws.reto.proyectodedwsdedonregino.services.implementations.CVServiceImplementation;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cv")
public class CVController {

	private CVServiceImplementation cvServiceImplementation;
	
	public CVController(CVServiceImplementation cvServiceImplementation) {
		super();
		this.cvServiceImplementation = cvServiceImplementation;
	}
	
	@GetMapping("/{idUsuario}")
	public String mostrarCV(
			@PathVariable Long idUsuario,
			HttpSession session,
			Model model) {
		
		Usuario usuario = (Usuario) session.getAttribute("usuario");
		if (usuario == null) {
			return "redirect:/";
		}
		if (!usuario.getId().equals(idUsuario)) {
			return "redirect:/cv/" + usuario.getId();
		}
		
		CVCompletoRequestDTO cvDTO = new CVCompletoRequestDTO();
		cvDTO.setId(usuario.getId());
		cvDTO.setExperiencias(new ArrayList<>());
		cvDTO.setFormaciones(new ArrayList<>());
		cvDTO.setAptitudes(new ArrayList<>());
		
		Optional<CVCompletoResponseDTO> cvExistente =
				cvServiceImplementation.obtenerCVPorUsuario(usuario.getId());
		
		if (cvExistente.isPresent()) {
			CVCompletoResponseDTO cv = cvExistente.get();

			if (cv.getExperiencias() != null) {
				cvDTO.setExperiencias(new ArrayList<>(cv.getExperiencias()));
			}
			if (cv.getFormaciones() != null) {
				cvDTO.setFormaciones(new ArrayList<>(cv.getFormaciones()));
			}
			if (cv.getAptitudes() != null) {
				cvDTO.setAptitudes(new ArrayList<>(cv.getAptitudes()));
			}
			if (cv.getConduccion() != null) {
				cvDTO.setConduccion(cv.getConduccion());
			}
		}
		
		model.addAttribute("usuario", usuario);
		model.addAttribute("cvDTO", cvDTO);
		
		return "cv";
	}
	
	@PostMapping("/{idUsuario}")
	public String guardarCV(
			@PathVariable Long idUsuario,
			@ModelAttribute("cvDTO") CVCompletoRequestDTO cvDTO,
			HttpSession session,
			RedirectAttributes redirectAttributes) {
		
		Usuario usuario = (Usuario) session.getAttribute("usuario");
		if (usuario == null) {
			return "redirect:/";
		}
		
		// Forzamos el id desde la sesión para evitar manipulaciones desde el HTML o la URL
		cvDTO.setId(usuario.getId());
		cvServiceImplementation.guardarCV(cvDTO, session);
		
		redirectAttributes.addFlashAttribute("mensajeOk", "CV guardado correctamente");
		return "redirect:/cv/" + usuario.getId();
	}
	
}