package com.Jorge.practica_programada.repository;


import com.Jorge.practica_programada.domain.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}