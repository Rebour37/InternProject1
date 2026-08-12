package com.InternProject.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ModbusData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int address;
    private String type;
    private float value;
    private LocalDateTime timestamp;

    public int getAddress() {return address;}

    public void setAddress(int address) {this.address = address;}

    public Long getId() {return id;}

    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public LocalDateTime getTimestamp() {return timestamp;}

    public void setTimestamp(LocalDateTime timestamp) {this.timestamp = timestamp;}

    public String getType() {return type;}

    public void setType(String type) {this.type = type;}

    public float getValue() {return value;}

    public void setValue(float value) {this.value = value;}

}