package dws.reto.proyectodedwsdedonregino.dtos;

public class AptitudRequestDTO {

	String nombreApt;
	String descripcionApt;
	
	public AptitudRequestDTO() {};
	
	public AptitudRequestDTO(String nombre, String descripcion) {
		super();
		this.nombreApt = nombre;
		this.descripcionApt = descripcion;
	}
	
	public String getNombre() {
		return nombreApt;
	}

	public void setNombre(String nombre) {
		this.nombreApt = nombre;
	}

	public String getDescripcion() {
		return descripcionApt;
	}

	public void setDescripcion(String descripcion) {
		this.descripcionApt = descripcion;
	}
	
}
