package com.InternProject.config;
import com.InternProject.dto.ConnectionDto;
import com.InternProject.dto.ModbusConfigDto;
import com.InternProject.dto.ModbusDataDto;
import com.InternProject.dto.SensorDto;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;

@Service
public class ConfigService {
    private List<SensorDto> sensors;
    private ConnectionDto connection;
    File file = new File("src/main/resources/modbus-config.json");

    @PostConstruct
    public void loadConfig()
    {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ModbusConfigDto data = objectMapper.readValue(file, ModbusConfigDto.class);
            sensors = data.getSensors();
            connection = data.getConnection();
        }catch (Exception e){
            System.out.println("JSON DOSYASI OKUNAMADI");
            e.printStackTrace();
        }
    }

    public ConnectionDto getConnection() {
        return connection;
    }
    public void setConnection(ConnectionDto connection) {
        this.connection = connection;
    }
    public List<SensorDto> getSensors() {
        return sensors;
    }
    public void setSensors(List<SensorDto> sensors) {
        this.sensors = sensors;
    }



}
