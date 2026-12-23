package dws.reto.proyectodedwsdedonregino.dtos;

import java.util.ArrayList;
import java.util.List;

public class CVCompletoRequestDTO {

	Long id; // id del Usuario
	List<FormacionRequestDTO> formaciones = new ArrayList<FormacionRequestDTO>();
	List<ExperienciaRequestDTO> experiencias = new ArrayList<ExperienciaRequestDTO>();
	List<AptitudRequestDTO> aptitudes = new ArrayList<AptitudRequestDTO>();
	ConduccionRequestDTO conduccion;
	
	public CVCompletoRequestDTO() {};
	
	public CVCompletoRequestDTO(Long id, List<FormacionRequestDTO> formaciones,
			List<ExperienciaRequestDTO> experiencias, List<AptitudRequestDTO> aptitudes,
			ConduccionRequestDTO conduccion) {
		super();
		this.id = id;
		this.formaciones = formaciones;
		this.experiencias = experiencias;
		this.aptitudes = aptitudes;
		this.conduccion = conduccion;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<FormacionRequestDTO> getFormaciones() {
		return formaciones;
	}

	public void setFormaciones(List<FormacionRequestDTO> formaciones) {
		this.formaciones = formaciones;
	}

	public List<ExperienciaRequestDTO> getExperiencias() {
		return experiencias;
	}

	public void setExperiencias(List<ExperienciaRequestDTO> experiencias) {
		this.experiencias = experiencias;
	}

	public List<AptitudRequestDTO> getAptitudes() {
		return aptitudes;
	}

	public void setAptitudes(List<AptitudRequestDTO> aptitudes) {
		this.aptitudes = aptitudes;
	}

	public ConduccionRequestDTO getConduccion() {
		return conduccion;
	}

	public void setConduccion(ConduccionRequestDTO conduccion) {
		this.conduccion = conduccion;
	}
	
}
