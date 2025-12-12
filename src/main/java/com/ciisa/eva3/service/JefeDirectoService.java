package com.ciisa.eva3.service;

import com.ciisa.eva3.entity.JefeDirecto;
import com.ciisa.eva3.exception.ResourceNotFoundException;
import com.ciisa.eva3.repository.JefeDirectoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JefeDirectoService {

    private final JefeDirectoRepository jefeDirectoRepository;

    public JefeDirectoService(JefeDirectoRepository jefeDirectoRepository) {
        this.jefeDirectoRepository = jefeDirectoRepository;
    }

    public JefeDirecto crear(JefeDirecto jefeDirecto) {
        return jefeDirectoRepository.save(jefeDirecto);
    }

    public List<JefeDirecto> listar() {
        return jefeDirectoRepository.findAll();
    }

    public JefeDirecto buscarPorId(Long id) {
        return jefeDirectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("JefeDirecto", id));
    }

    @Transactional
    public JefeDirecto actualizar(Long id, JefeDirecto jefeDirectoActualizado) {
        JefeDirecto jefeDirecto = buscarPorId(id);
        jefeDirecto.setNombre(jefeDirectoActualizado.getNombre());
        jefeDirecto.setCorreo(jefeDirectoActualizado.getCorreo());
        jefeDirecto.setTelefono(jefeDirectoActualizado.getTelefono());
        return jefeDirectoRepository.save(jefeDirecto);
    }

    @Transactional
    public void eliminar(Long id) {
        JefeDirecto jefeDirecto = buscarPorId(id);
        jefeDirectoRepository.delete(jefeDirecto);
    }
}
