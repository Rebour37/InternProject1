package com.InternProject.repository;

import com.InternProject.entity.ModbusData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModbusDataRepository extends JpaRepository<ModbusData, Long> {

}
