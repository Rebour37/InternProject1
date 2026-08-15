package com.InternProject.dto;

import java.util.List;

public class ModbusConfigDto {

    private List<SensorDto> sensors;
    private ConnectionDto connection;

    public List<SensorDto> getSensors() {
        return sensors;
    }

    public void setSensors(List<SensorDto> sensors) {
        this.sensors = sensors;
    }

    public ConnectionDto getConnection() {
        return connection;
    }

    public void setConnection(ConnectionDto connection) {
        this.connection = connection;
    }
}