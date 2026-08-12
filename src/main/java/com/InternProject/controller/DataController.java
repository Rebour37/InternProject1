package com.InternProject.controller;

import com.InternProject.entity.ModbusData;
import com.InternProject.service.DataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/data")
public class DataController {
    private DataService dataService;
    public DataController(DataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping
    public List<ModbusData> getData() {
        return dataService.getAllData();

    }


}
