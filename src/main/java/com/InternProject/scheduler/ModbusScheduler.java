package com.InternProject.scheduler;

import com.InternProject.config.ConfigService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ModbusScheduler {
    private final ConfigService configService;

    public ModbusScheduler(ConfigService configService) {
        this.configService = configService;
    }

    @Scheduled(fixedDelay = 5000)
    public void collectModbusData() {

        System.out.println(
                "Modbus okuma tetiklendi -> "
                        + configService.getConnection().getIp()
                        + ":"
                        + configService.getConnection().getPort());
    }
}