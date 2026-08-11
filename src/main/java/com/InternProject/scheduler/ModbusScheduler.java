package com.InternProject.scheduler;

import com.InternProject.config.ConfigService;
import com.InternProject.service.ModbusService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ModbusScheduler {
    private final ConfigService configService;
    private ModbusService modbusService;

    public ModbusScheduler(ConfigService configService, ModbusService modbusService) {
        this.modbusService = modbusService;
        this.configService = configService;
    }

    @Scheduled(fixedDelay = 5000)
    public void collectModbusData() {
        modbusService.readSensor();
}
}