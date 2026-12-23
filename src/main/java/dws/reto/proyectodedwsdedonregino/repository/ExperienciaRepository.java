package dws.reto.proyectodedwsdedonregino.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dws.reto.proyectodedwsdedonregino.entities.Experiencia;

public interface ExperienciaRepository extends JpaRepository<Experiencia, Long> {
	
	// No necesitamos ningun metodo derivado actualmente
	
}
