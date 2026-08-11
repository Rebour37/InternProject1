package com.InternProject.modbus;

import org.springframework.stereotype.Component;

@Component
public class ModbusGetType {
    public int getQuanity(String type) {
        return switch (type) {
            case "INT16", "UINT16" -> 1;
            case "INT32", "UINT32", "FLOAT32" -> 2;
            case "INT64", "UINT64", "FLOAT64" -> 4;
            default -> 0;
        };
    }
    }