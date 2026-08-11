package com.InternProject.service;

import com.InternProject.dto.ModbusDataDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class DataProcessingService {
    public List<ModbusDataDto> processData(List<ModbusDataDto> dataList) {
        List<ModbusDataDto> processedData = new ArrayList<>();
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

            processedData.add(data);
        }
        return processedData;
    }
}