package com.InternProject.service;

import com.InternProject.config.ConfigService;
import com.InternProject.config.ThresholdControl;
import com.InternProject.dto.ModbusDataDto;
import com.InternProject.dto.SensorDto;
import com.InternProject.modbus.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ModbusService {
    private ConfigService configService;
    private ModbusCreateRequest modbusCreateRequest;
    private ModbusReadRegister modbusReadRegister;
    private ModbusClient modbusClient;
    private ModbusGetType modbusGetType;
    private ThresholdControl thresholdControl;
private ModbusSendRequest modbusSendRequest;

    public ModbusService(ThresholdControl thresholdControl,ConfigService configService,ModbusSendRequest modbusSendRequest, ModbusCreateRequest modbusCreateRequest, ModbusReadRegister modbusReadRegister, ModbusClient modbusClient, ModbusGetType modbusGetType) {
        this.modbusGetType = modbusGetType;
        this.thresholdControl = thresholdControl;
        this.configService = configService;
        this.modbusClient = modbusClient;
        this.modbusReadRegister = modbusReadRegister;
        this.modbusCreateRequest = modbusCreateRequest;
       this.modbusSendRequest = modbusSendRequest;
    }

    public List<ModbusDataDto> readSensor() {
        int unitId = configService.getConnection().getUnitId();
      float value;
        List<SensorDto> registers = configService.getSensors();;
        List<ModbusDataDto> modbusDataList = new ArrayList<>();
        modbusClient.connect();
        for (SensorDto sensor : registers) {
           int quantity = modbusGetType.getQuanity(sensor.getType());
           if(quantity == 0)
           {
               System.out.println("HATALI TYPE GİRİŞİ");
               continue;
           }
            byte[] request = modbusCreateRequest.createRequest(sensor.getAddress(), quantity, unitId);
            byte[] response = modbusSendRequest.sendRequest(request, quantity);
            if(response == null)
            {
                System.out.println(sensor+":Response Alınamadı...");
                   continue;
            }
            value = modbusReadRegister.readResponse(response, quantity);
            if(value == -1)
            {
                System.out.println(sensor+":Deger Alınamadı...");
continue;
            }

            ModbusDataDto data = new ModbusDataDto();
            data.setName(sensor.getName());
            data.setAddress(sensor.getAddress());
            data.setType(sensor.getType());
            data.setValue(value);
            data.setWarning(sensor.getWarning());
            modbusDataList.add(data);
            thresholdControl.controlThreshold(data);


        }

   return modbusDataList; }

}
