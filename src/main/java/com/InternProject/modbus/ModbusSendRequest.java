package com.InternProject.modbus;

import java.io.IOException;
import java.net.Socket;

public class ModbusSendRequest {

    private ModbusClient modbusClient;
    private Socket socket;
    ModbusSendRequest(ModbusClient modbusClient)
    {
        this.modbusClient = modbusClient;
    }
    public byte[] sendRequest(byte[] request,int quantity) {
        try {
            socket = modbusClient.getSocket();
            socket.getOutputStream().write(request);
            socket.getOutputStream().flush();
            int responseLength = 9 + (quantity * 2);
            return socket.getInputStream().readNBytes(responseLength);


        } catch (IOException e) {
            System.out.println("Request Gönderilemedi");
            return null;
        }
    }

}
