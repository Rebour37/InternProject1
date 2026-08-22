package com.InternProject.modbus;

import com.InternProject.config.ConfigService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.Socket;

@Service
public class ModbusClient {
    private ConfigService configService;
private Socket socket;

public ModbusClient(ConfigService configService){
    this.configService = configService;
}
    public void connect() {
    String ip = configService.getConnection().getIp();
    int port = configService.getConnection().getPort();

        while (true) {
            try {
                if (socket == null || socket.isClosed() || !socket.isConnected()) {
                    socket = new Socket(ip, port);
                    System.out.println("Socket Bağlantısı Oluşturuldu");
                }
                break;
            } catch (IOException e) {
                System.out.println("Socket Bağlantısı Oluşturulamadı");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
    public Socket getSocket() {
        return socket;}
}
