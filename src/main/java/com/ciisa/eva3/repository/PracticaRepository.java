package com.ciisa.eva3.repository;

import com.ciisa.eva3.entity.Practica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PracticaRepository extends JpaRepository<Practica, Long> {
    
    List<Practica> findByEstudianteId(Long estudianteId);
}
