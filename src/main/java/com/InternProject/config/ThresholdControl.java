package com.InternProject.config;

import com.InternProject.dto.ModbusDataDto;
import com.InternProject.dto.SensorDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ThresholdControl {
    private ConfigService configService;
    public ThresholdControl(ConfigService configService)
    {
        this.configService = configService;
    }
    public void controlThreshold(ModbusDataDto sensor){
        int threshold = sensor.getWarning();
        float value = sensor.getValue();
        if(value > threshold)
        {
            System.out.println("ALARM! ALARM! ALARM! "+sensor.getName()+"KRİTİK SEVİYEYİ AŞMIŞTIR  DEĞER = "+sensor.getValue());
        }
        else if(value == threshold)
        {
            System.out.println("ALARM! ALARM! "+sensor.getName()+"KRİTİK SEVİYEYE YAKLAŞMIŞTIR  DEĞER = "+sensor.getValue());
        }

    }

}
