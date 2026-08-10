package com.InternProject.modbus;

import com.InternProject.config.ConfigService;
import com.InternProject.dto.ConnectionDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.Socket;

@Service
public class ModbusClient {
    private ConfigService configService;
private String ip;
private int port;


private Socket socket;

public ModbusClient(ConfigService service){
    configService = service;
    ip = configService.getConnection().getIp();
    port = configService.getConnection().getPort();
}
public void connect() {
    try {
        if (( socket == null || socket.isConnected()) == false  || socket.isClosed()) {
            socket = new Socket(ip, port);
            System.out.println("Socket Bağlantısı Oluşturuldu");
        }
    } catch (IOException e) {
        System.out.println("Socket Bağlantısı Oluşturulamadı");
    }
}
    public Socket getSocket() {
        return socket;}
}
