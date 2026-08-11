package com.InternProject.modbus;

import com.InternProject.config.ConfigService;
import com.InternProject.dto.ModbusDataDto;
import com.InternProject.dto.SensorDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ModbusProtocol {
    private ConfigService configService;
    private ModbusCreateRequest modbusCreateRequest;
    private ModbusReadRegister modbusReadRegister;
    private ModbusClient modbusClient;
    private ModbusGetType modbusGetType;

    private int unitId;
    private int quantity;
    private float value;

    private List<SensorDto> registers;


    public ModbusProtocol(ConfigService configService, ModbusCreateRequest modbusCreateRequest, ModbusReadRegister modbusReadRegister, ModbusClient modbusClient,ModbusGetType modbusGetType) {
        this.modbusGetType = modbusGetType;
        this.modbusClient = modbusClient;
        this.modbusReadRegister = modbusReadRegister;
        this.modbusCreateRequest = modbusCreateRequest;
        this.configService = configService;

        unitId = configService.getConnection().getUnitId();
        registers = configService.getSensors();
    }

    public List<ModbusDataDto> readSensor() {
        List<ModbusDataDto> modbusDataList = new ArrayList<>();
        modbusClient.connect();
        for (SensorDto sensor : registers) {
           quantity = modbusGetType.getQuanity(sensor.getType());
           if(quantity == 0)
           {
               System.out.println("HATALI TYPE GİRİŞİ");
               continue;
           }
            byte[] request = modbusCreateRequest.createRequest(sensor.getAddress(), quantity, unitId);
            byte[] response = modbusCreateRequest.sendRequest(request, quantity);
            if(response == null)
            {
                System.out.println(sensor+":Response Alınamadı...");
                   continue;
            }
            value = modbusReadRegister.readResponse(response, quantity);

            ModbusDataDto data = new ModbusDataDto();
            data.setName(sensor.getName());
            data.setAddress(sensor.getAddress());
            data.setType(sensor.getType());
            data.setValue(value);
            modbusDataList.add(data);
        }
   return modbusDataList; }
>>>>>>> feature/modbus-berat

}
