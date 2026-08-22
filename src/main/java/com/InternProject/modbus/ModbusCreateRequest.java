package com.InternProject.modbus;
import org.springframework.stereotype.Component;

@Component
public class ModbusCreateRequest {

    int transactionId = 1;
    int protocolId = 0;
   ;
    public byte[] createRequest(int address, int quantity, int unitId) {
        byte[] request = new byte[12];
        request[0] = (byte) (transactionId >> 8);
        request[1] = (byte) transactionId;

        request[2] = (byte) (protocolId >> 8);
        request[3] = (byte) protocolId;

        request[4] = 0;
        request[5] = 6;

        request[6] = (byte) unitId;

        request[7] = 0x03;

        request[8] = (byte) (address >> 8);
        request[9] = (byte) address;

        request[10] = (byte) (quantity >> 8);
        request[11] = (byte) quantity;

        return request;
    }

}
