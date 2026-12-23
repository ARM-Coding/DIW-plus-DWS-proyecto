package dws.reto.proyectodedwsdedonregino.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario", schema = "miniProyectoDWS")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Long id;
	
	@Column(name = "email", unique = true, nullable = false)
	private String email;
	
	@Column(name = "password", nullable = false)
	private String password;
	
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinColumn(name = "id_conduccion", foreignKey = @ForeignKey(name = "fk_conduccion_idConduccion"))
	private Conduccion conduccion;
	
	/*
	 * Constructores
	 */
	
	public Usuario() {};
	
	public Usuario(Long id, String email, String password, Conduccion conduccion) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.conduccion = conduccion;
	}
	
	/*
	 * Getters & Setters
	 */
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public Conduccion getConduccion() {
		return conduccion;
	}

	public void setConduccion(Conduccion conduccion) {
		this.conduccion = conduccion;
	}
	
}
