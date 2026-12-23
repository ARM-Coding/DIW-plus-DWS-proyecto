package dws.reto.proyectodedwsdedonregino.dtos;

import java.time.LocalDate;

public class FormacionRequestDTO {

	String nombreTitulacion;
	LocalDate fechaCert;
	String descripcionFor;
	
	public FormacionRequestDTO() {};
	
	public FormacionRequestDTO(String nombreTitulacion, LocalDate fecha, String descripcion) {
		super();
		this.nombreTitulacion = nombreTitulacion;
		this.fechaCert = fecha;
		this.descripcionFor = descripcion;
	}
	
	public String getNombreTitulacion() {
		return nombreTitulacion;
	}

	public void setNombreTitulacion(String nombreTitulacion) {
		this.nombreTitulacion = nombreTitulacion;
	}

	public LocalDate getFecha() {
		return fechaCert;
	}

	public void setFecha(LocalDate fecha) {
		this.fechaCert = fecha;
	}

	public String getDescripcion() {
		return descripcionFor;
	}

	public void setDescripcion(String descripcion) {
		this.descripcionFor = descripcion;
	}
	
}
