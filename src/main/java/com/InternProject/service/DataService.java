package com.InternProject.service;

import com.InternProject.entity.ModbusData;
import com.InternProject.repository.ModbusDataRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DataService {

    private final ModbusDataRepository modbusDataRepository;

    public DataService(ModbusDataRepository modbusDataRepository) {
        this.modbusDataRepository = modbusDataRepository;
    }

    public List<ModbusData> getAllData() {
        return modbusDataRepository.findAll();
    }
}