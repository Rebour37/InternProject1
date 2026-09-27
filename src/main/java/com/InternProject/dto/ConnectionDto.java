package com.InternProject.dto;

public class ConnectionDto {
    private String ip;
    private int port;
    private int unitId;
    private String Endian;







    public String getEndian() {return Endian;}

    public void setEndian(String endian) {Endian = endian;}

    public int getUnitId() {
        return unitId;
    }

    public void setUnitId(int unitId) {
        this.unitId = unitId;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }
}
