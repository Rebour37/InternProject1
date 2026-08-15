package com.InternProject.scheduler;

import com.InternProject.config.ConfigService;
import com.InternProject.service.DataProcessingService;
import com.InternProject.service.ModbusService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.xml.crypto.Data;

@Component
public class ModbusScheduler {
    private final ConfigService configService;
    private ModbusService modbusService;
private DataProcessingService dataProcessingService;
    public ModbusScheduler(ConfigService configService, ModbusService modbusService, DataProcessingService dataProcessingService) {
        this.modbusService = modbusService;
        this.configService = configService;
        this.dataProcessingService = dataProcessingService;
    }

    @Scheduled(fixedDelay = 5000)
    public void collectModbusData() {
        dataProcessingService.processData(modbusService.readSensor());
}
}