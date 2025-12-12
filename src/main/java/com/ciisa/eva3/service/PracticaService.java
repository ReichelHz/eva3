package com.ciisa.eva3.service;

import com.ciisa.eva3.entity.Practica;
import com.ciisa.eva3.exception.ResourceNotFoundException;
import com.ciisa.eva3.repository.PracticaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PracticaService {

    private final PracticaRepository practicaRepository;

    public PracticaService(PracticaRepository practicaRepository) {
        this.practicaRepository = practicaRepository;
    }

    public Practica crear(Practica practica) {
        return practicaRepository.save(practica);
    }

    public List<Practica> listar() {
        return practicaRepository.findAll();
    }

    public Practica buscarPorId(Long id) {
        return practicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Practica", id));
    }

    @Transactional
    public Practica actualizar(Long id, Practica practicaActualizada) {
        Practica practica = buscarPorId(id);
        practica.setFechaInicio(practicaActualizada.getFechaInicio());
        practica.setFechaTermino(practicaActualizada.getFechaTermino());
        practica.setDescripcion(practicaActualizada.getDescripcion());
        practica.setEstudiante(practicaActualizada.getEstudiante());
        practica.setEmpresa(practicaActualizada.getEmpresa());
        practica.setJefeDirecto(practicaActualizada.getJefeDirecto());
        practica.setProfesorSupervisor(practicaActualizada.getProfesorSupervisor());
        return practicaRepository.save(practica);
    }

    @Transactional
    public void eliminar(Long id) {
        Practica practica = buscarPorId(id);
        practicaRepository.delete(practica);
    }
}
