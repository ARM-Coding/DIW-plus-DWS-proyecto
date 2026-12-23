package dws.reto.proyectodedwsdedonregino.services.implementations;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dws.reto.proyectodedwsdedonregino.dtos.AptitudRequestDTO;
import dws.reto.proyectodedwsdedonregino.dtos.CVCompletoRequestDTO;
import dws.reto.proyectodedwsdedonregino.dtos.CVCompletoResponseDTO;
import dws.reto.proyectodedwsdedonregino.dtos.ConduccionRequestDTO;
import dws.reto.proyectodedwsdedonregino.dtos.ExperienciaRequestDTO;
import dws.reto.proyectodedwsdedonregino.dtos.FormacionRequestDTO;
import dws.reto.proyectodedwsdedonregino.dtos.LoginRequestDTO;
import dws.reto.proyectodedwsdedonregino.entities.Conduccion;
import dws.reto.proyectodedwsdedonregino.entities.Usuario;
import dws.reto.proyectodedwsdedonregino.repository.AptitudRepository;
import dws.reto.proyectodedwsdedonregino.repository.ExperienciaRepository;
import dws.reto.proyectodedwsdedonregino.repository.FormacionRepository;
import dws.reto.proyectodedwsdedonregino.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;

@Service
public class CVServiceImplementation {
	
	private UsuarioRepository usuarioRepository;
	private ExperienciaRepository experienciaRepository;
	private FormacionRepository formacionRepository;
	private AptitudRepository aptitudRepository;
	
	public CVServiceImplementation(UsuarioRepository usuarioRepository, ExperienciaRepository experienciaRepository,
			FormacionRepository formacionRepository, AptitudRepository aptitudRepository) {
		super();
		this.usuarioRepository = usuarioRepository;
		this.experienciaRepository = experienciaRepository;
		this.formacionRepository = formacionRepository;
		this.aptitudRepository = aptitudRepository;
	}
	
	@Transactional(readOnly = true)
	public Optional<CVCompletoResponseDTO> obtenerCVPorUsuario(Long idUsuario) {
		
		Optional<Usuario> user = usuarioRepository.findById(idUsuario);
		
		if (user.isEmpty()) {
			return Optional.empty(); // Si no se encuentra, terminamos la ejecución ya aquí
		}
		
		Usuario userFound = user.get(); // Esto solo se ejecuta si el "if" anterior es false
		
		List<FormacionRequestDTO> formaciones = formacionRepository.findById(idUsuario)
		        .stream()
		        .map(f -> new FormacionRequestDTO(
		                f.getNombreTitulación(),
		                f.getFecha(),
		                f.getDescripcion()))
		        .toList();
		
		List<ExperienciaRequestDTO> experiencias = experienciaRepository.findById(idUsuario)
		        .stream()
		        .map(e -> new ExperienciaRequestDTO(
		                e.getNombreEmpresa(),
		                e.getFechaComienzo(),
		                e.getFechaFinalizacion(),
		                e.getPuesto(),
		                e.getDescripcion()))
		        .toList();
		
		List<AptitudRequestDTO> aptitudes = aptitudRepository.findById(idUsuario)
		        .stream()
		        .map(a -> new AptitudRequestDTO(
		                a.getNombre(),
		                a.getDescripcion()))
		        .toList();
		
		ConduccionRequestDTO conduccion = null;

		if (userFound.getConduccion() != null) {
			conduccion = new ConduccionRequestDTO(
					userFound.getConduccion().isTieneCarnet(),
					userFound.getConduccion().isTieneVehiculo());
		}
		
		CVCompletoResponseDTO CVresponse = new CVCompletoResponseDTO(
		        userFound.getEmail(),
		        formaciones,
		        experiencias,
		        aptitudes,
		        conduccion);
		
		
		return Optional.of(CVresponse);
	}
	
	public void guardarCV(CVCompletoRequestDTO cvDto, HttpSession session) {				
		
		Usuario usuario = usuarioRepository.findById(Long.parseLong(session.getId())).orElseThrow(() -> new RuntimeException("No se encuentra al alunmo."));
		
		List<ExperienciaRequestDTO> newExperiencias = cvDto.getExperiencias();
		List<FormacionRequestDTO> newFormaciones = cvDto.getFormaciones();
		List<AptitudRequestDTO> newAptitudes = cvDto.getAptitudes();
		ConduccionRequestDTO newConduccion = cvDto.getConduccion();
		if (newConduccion != null) {
			Conduccion conduccion = usuario.getConduccion();
			if (conduccion == null) {
				conduccion = new Conduccion();
				usuario.setConduccion(conduccion);
			}
			conduccion.setTieneCarnet(newConduccion.isTieneCarnet());
	        conduccion.setTieneVehiculo(newConduccion.isTieneVehiculo());
		}

			String email = usuario.getEmail();

		CVCompletoResponseDTO CVDownload = new CVCompletoResponseDTO(
				email,
				newFormaciones,
				newExperiencias,
				newAptitudes,
				newConduccion
				);
		
		usuarioRepository.save(usuario);
		
	}
	
}
