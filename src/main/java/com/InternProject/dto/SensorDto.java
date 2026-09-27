package com.InternProject.dto;

public class SensorDto {
    private String name;
    private int address;
    private String type;
    private int Warning;





    public int getWarning() {return Warning;}

    public void setWarning(int warning) {Warning = warning;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public int getAddress() {return address;   }

    public void setAddress(int address) {this.address = address;}

    public String getType() {return type;}

    public void setType(String type) {this.type = type;}
}
