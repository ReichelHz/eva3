package com.ciisa.eva3.service;

import com.ciisa.eva3.entity.Estudiante;
import com.ciisa.eva3.exception.ResourceNotFoundException;
import com.ciisa.eva3.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public Estudiante crear(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    public Estudiante buscarPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante", id));
    }

    @Transactional
    public Estudiante actualizar(Long id, Estudiante estudianteActualizado) {
        Estudiante estudiante = buscarPorId(id);
        estudiante.setNombreCompleto(estudianteActualizado.getNombreCompleto());
        estudiante.setCarrera(estudianteActualizado.getCarrera());
        estudiante.setCorreo(estudianteActualizado.getCorreo());
        estudiante.setTelefono(estudianteActualizado.getTelefono());
        return estudianteRepository.save(estudiante);
    }

    @Transactional
    public void eliminar(Long id) {
        Estudiante estudiante = buscarPorId(id);
        estudianteRepository.delete(estudiante);
    }
}
