package com.smartmall.smartmall.repository;

import com.smartmall.smartmall.model.DatoAmbiental;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DatoAmbientalRepository extends JpaRepository<DatoAmbiental, Long> {

    Optional<DatoAmbiental> findTopByOrderByFechaRegistroDesc();

}