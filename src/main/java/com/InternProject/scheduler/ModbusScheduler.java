package com.InternProject.scheduler;

import com.InternProject.config.ConfigService;
import com.InternProject.modbus.ModbusProtocol;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ModbusScheduler {
    private final ConfigService configService;
    private ModbusProtocol modbusProtocol;

    public ModbusScheduler(ConfigService configService,ModbusProtocol modbusProtocol) {
        this.modbusProtocol = modbusProtocol;
        this.configService = configService;
    }

    @Scheduled(fixedDelay = 5000)
    public void collectModbusData() {
        modbusProtocol.readSensor();
}
}