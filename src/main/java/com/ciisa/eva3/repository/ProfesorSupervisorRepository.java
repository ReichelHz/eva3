package com.ciisa.eva3.repository;

import com.ciisa.eva3.entity.ProfesorSupervisor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfesorSupervisorRepository extends JpaRepository<ProfesorSupervisor, Long> {
}
