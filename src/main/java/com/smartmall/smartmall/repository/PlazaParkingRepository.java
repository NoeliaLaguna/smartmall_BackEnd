package com.smartmall.smartmall.repository;

import com.smartmall.smartmall.model.PlazaParking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlazaParkingRepository extends JpaRepository<PlazaParking, Long> {

    List<PlazaParking> findByOcupadaFalse();

}