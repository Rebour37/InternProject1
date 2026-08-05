package com.InternProject.dto;

import java.util.List;

public class ModbusConfigDto {
    private List<SensorDto> registers;
    private ConnectionDto connection;

    public List<SensorDto> getRegisters() {
        return registers;
    }

    public void setRegisters(List<SensorDto> registers) {
        this.registers = registers;
    }

    public ConnectionDto getConnection() {
        return connection;
    }

    public void setConnection(ConnectionDto connection) {
        this.connection = connection;
    }
}