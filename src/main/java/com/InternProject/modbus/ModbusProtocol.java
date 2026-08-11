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

    private int unitId;
    private int quantity;

    private List<SensorDto> registers;
    private List<ModbusDataDto> modbusDataList = new ArrayList<>();

private float value;


    public ModbusProtocol(ConfigService service,ModbusCreateRequest RequestProtocol,ModbusReadRegister readValue,ModbusClient client){
        modbusClient = client;
        modbusReadRegister = readValue;
        modbusCreateRequest = RequestProtocol;
        configService = service;
        unitId = configService.getConnection().getUnitId();
        registers = configService.getSensors();
    }

    public List<ModbusDataDto> readSensor() {
        modbusDataList.clear();
        modbusClient.connect();
        for (SensorDto sensor : registers) {
if(sensor.getType().equals("FLOAT32"))
{
    quantity = 2;
}
else {
    quantity = 1;
}
byte[] request = modbusCreateRequest.createRequest(sensor.getAddress(),quantity,unitId);
byte[] response = modbusCreateRequest.sendRequest(request,quantity);
value = modbusReadRegister.readResponse(response,quantity);
ModbusDataDto data = new ModbusDataDto();
data.setName(sensor.getName());
data.setAddress(sensor.getAddress());
data.setType(sensor.getType());
data.setValue(value);
modbusDataList.add(data);

        }
       return modbusDataList;}

}
