package com.ciisa.eva3.repository;

import com.ciisa.eva3.entity.JefeDirecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JefeDirectoRepository extends JpaRepository<JefeDirecto, Long> {
}
