package com.Jorge.practica_programada.service;

import com.Jorge.practica_programada.domain.Curso;
import com.Jorge.practica_programada.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    public void guardar(Curso curso) {
        cursoRepository.save(curso);
    }

    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }
}