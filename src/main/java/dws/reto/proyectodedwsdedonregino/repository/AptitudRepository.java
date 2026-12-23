package dws.reto.proyectodedwsdedonregino.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dws.reto.proyectodedwsdedonregino.entities.Aptitud;

public interface AptitudRepository extends JpaRepository<Aptitud, Long> {
	
	// No necesitamos ningun metodo derivado actualmente
	
}
