package com.InternProject.dto;

public class ModbusDataDto {
    private String name;
    private int address;
    private String type;
    private int Warning;
    private float value;





    public int getWarning() {return Warning;}

    public void setWarning(int warning) {Warning = warning;}

    public float getValue() {return value;}

    public void setValue(float value) {
        this.value = value;}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAddress() {
        return address;
    }

    public void setAddress(int address) {
        this.address = address;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
