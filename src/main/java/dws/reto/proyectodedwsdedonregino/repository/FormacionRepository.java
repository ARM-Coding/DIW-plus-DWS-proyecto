package dws.reto.proyectodedwsdedonregino.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dws.reto.proyectodedwsdedonregino.entities.Formacion;

public interface FormacionRepository extends JpaRepository<Formacion, Long> {
	
	// No necesitamos ningun metodo derivado actualmente
	
}
