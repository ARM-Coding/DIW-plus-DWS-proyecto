package dws.reto.proyectodedwsdedonregino.dtos;

import java.util.List;

public class CVCompletoResponseDTO {

	String email;
	List<FormacionRequestDTO> formaciones;
	List<ExperienciaRequestDTO> experiencias;
	List<AptitudRequestDTO> aptitudes;
	ConduccionRequestDTO conduccion;
	
	public CVCompletoResponseDTO() {};
	
	public CVCompletoResponseDTO(String email, List<FormacionRequestDTO> formaciones,
			List<ExperienciaRequestDTO> experiencias, List<AptitudRequestDTO> aptitudes,
			ConduccionRequestDTO conduccion) {
		super();
		this.email = email;
		this.formaciones = formaciones;
		this.experiencias = experiencias;
		this.aptitudes = aptitudes;
		this.conduccion = conduccion;
	}
	
	public String getEmail() {
		return email;
	}

	public List<FormacionRequestDTO> getFormaciones() {
		return formaciones;
	}

	public List<ExperienciaRequestDTO> getExperiencias() {
		return experiencias;
	}

	public List<AptitudRequestDTO> getAptitudes() {
		return aptitudes;
	}

	public ConduccionRequestDTO getConduccion() {
		return conduccion;
	}
	
}
