package dws.reto.proyectodedwsdedonregino.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "aptitud", schema = "miniProyectoDWS")
public class Aptitud {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_aptitudes")
	private Long idAptitudes;

	@Column(name = "nombre")
	private String nombre;

	@Column(name = "descripcion", length = 300)
	private String descripcion;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_usuario", foreignKey = @ForeignKey(name = "fk_aptitudes_usuario"))
	private Usuario usuario;
	
	// Constructores
	
	public Aptitud() {};
	
	public Aptitud(Long idAptitudes, String nombre, String descripcion, Usuario usuario) {
		super();
		this.idAptitudes = idAptitudes;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.usuario = usuario;
	}
	
	// Getters & Setters
	
	public Long getIdAptitudes() {
		return idAptitudes;
	}

	public void setIdAptitudes(Long idAptitudes) {
		this.idAptitudes = idAptitudes;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

}
