package dws.reto.proyectodedwsdedonregino.dtos;

import java.time.LocalDate;

public class ExperienciaRequestDTO {

	String nombreEmpresa;
	LocalDate fechaComienzo;
	LocalDate fechaFinalizacion;
	String puesto;
	String descripcionExp;
	
	public ExperienciaRequestDTO() {};
	
	public ExperienciaRequestDTO(String nombreEmpresa, LocalDate fechaComienzo, LocalDate fechaFinalizacion,
			String puesto, String descripcion) {
		super();
		this.nombreEmpresa = nombreEmpresa;
		this.fechaComienzo = fechaComienzo;
		this.fechaFinalizacion = fechaFinalizacion;
		this.puesto = puesto;
		this.descripcionExp = descripcion;
	}
	
	public String getNombreEmpresa() {
		return nombreEmpresa;
	}

	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
	}

	public LocalDate getFechaComienzo() {
		return fechaComienzo;
	}

	public void setFechaComienzo(LocalDate fechaComienzo) {
		this.fechaComienzo = fechaComienzo;
	}

	public LocalDate getFechaFinalizacion() {
		return fechaFinalizacion;
	}

	public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
		this.fechaFinalizacion = fechaFinalizacion;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public String getDescripcion() {
		return descripcionExp;
	}

	public void setDescripcion(String descripcion) {
		this.descripcionExp = descripcion;
	}
	
}
