package com.Jorge.practica_programada.repository;

import com.Jorge.practica_programada.domain.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}