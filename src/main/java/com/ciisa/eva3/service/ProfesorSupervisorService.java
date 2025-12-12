package com.ciisa.eva3.service;

import com.ciisa.eva3.entity.ProfesorSupervisor;
import com.ciisa.eva3.exception.ResourceNotFoundException;
import com.ciisa.eva3.repository.ProfesorSupervisorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProfesorSupervisorService {

    private final ProfesorSupervisorRepository profesorSupervisorRepository;

    public ProfesorSupervisorService(ProfesorSupervisorRepository profesorSupervisorRepository) {
        this.profesorSupervisorRepository = profesorSupervisorRepository;
    }

    public ProfesorSupervisor crear(ProfesorSupervisor profesorSupervisor) {
        return profesorSupervisorRepository.save(profesorSupervisor);
    }

    public List<ProfesorSupervisor> listar() {
        return profesorSupervisorRepository.findAll();
    }

    public ProfesorSupervisor buscarPorId(Long id) {
        return profesorSupervisorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ProfesorSupervisor", id));
    }

    @Transactional
    public ProfesorSupervisor actualizar(Long id, ProfesorSupervisor profesorActualizado) {
        ProfesorSupervisor profesor = buscarPorId(id);
        profesor.setNombre(profesorActualizado.getNombre());
        profesor.setCorreo(profesorActualizado.getCorreo());
        profesor.setTelefono(profesorActualizado.getTelefono());
        return profesorSupervisorRepository.save(profesor);
    }

    @Transactional
    public void eliminar(Long id) {
        ProfesorSupervisor profesor = buscarPorId(id);
        profesorSupervisorRepository.delete(profesor);
    }
}
