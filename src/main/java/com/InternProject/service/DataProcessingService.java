package com.InternProject.service;

import com.InternProject.dto.ModbusDataDto;
import org.springframework.stereotype.Service;
import com.InternProject.entity.ModbusData;
import java.time.LocalDateTime;
import com.InternProject.repository.ModbusDataRepository;

import java.util.List;
import java.util.ArrayList;

@Service
public class DataProcessingService {

    private final ModbusDataRepository modbusDataRepository;

    public DataProcessingService(ModbusDataRepository modbusDataRepository) {
        this.modbusDataRepository = modbusDataRepository;
    }

    public List<ModbusData> processData(List<ModbusDataDto> dataList) {

        List<ModbusData> processedData = new ArrayList<>();

        if (dataList == null || dataList.isEmpty()) {
            System.out.println("Modbus verisi alınamadı");
            return processedData;
        }

        for (ModbusDataDto data : dataList) {

            if (data == null) {
                continue;
            }

            if (data.getName() == null || data.getName().isBlank()) {
                continue;
            }

            if (data.getType() == null || data.getType().isBlank()) {
                continue;
            }

            if (Float.isNaN(data.getValue()) || Float.isInfinite(data.getValue())) {
                continue;
            }

            ModbusData modbusData = new ModbusData();

            modbusData.setName(data.getName());
            modbusData.setAddress(data.getAddress());
            modbusData.setType(data.getType());
            modbusData.setValue(data.getValue());
            modbusData.setTimestamp(LocalDateTime.now());

            processedData.add(modbusData);
        }
        modbusDataRepository.saveAll(processedData);
        return processedData;

    }
}