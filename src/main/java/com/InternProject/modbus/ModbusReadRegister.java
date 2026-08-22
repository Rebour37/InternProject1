package com.InternProject.modbus;

import com.InternProject.config.ConfigService;
import org.springframework.stereotype.Component;



@Component
public class ModbusReadRegister {
    private ConfigService configService;
    ModbusReadRegister(ConfigService configService)
    {
        this.configService = configService;
    }
    public float readResponse(byte[] response, int quanity) {

        if ("ABCD".equals(configService.getConnection().getEndian())) {
            if (quanity == 2) {
                int bits =
                        ((response[9] & 0xFF) << 24) |
                                ((response[10] & 0xFF) << 16) |
                                ((response[11] & 0xFF) << 8) |
                                (response[12] & 0xFF);

                float value = Float.intBitsToFloat(bits);
                return value;

            } else if (quanity == 1) {
                short value =
                        (short) (((response[9] & 0xFF) << 8) |
                                (response[10] & 0xFF));

                return value;
            } else {

                return -1;
            }
        }
        else if("BADC".equals(configService.getConnection().getEndian()))
        {
            if (quanity == 2) {
                int bits =
                        ((response[10] & 0xFF) << 24) |
                                ((response[9] & 0xFF) << 16) |
                                ((response[12] & 0xFF) << 8) |
                                (response[11] & 0xFF);

                float value = Float.intBitsToFloat(bits);
                return value;

            } else if (quanity == 1) {
                short value =
                        (short) (((response[9] & 0xFF) << 8) |
                                (response[10] & 0xFF));

                return value;
            } else {

                return -1;
            }
        }
        else if("CDAB".equals(configService.getConnection().getEndian()))
        {
            if (quanity == 2) {
                int bits =
                        ((response[11] & 0xFF) << 24) |
                                ((response[12] & 0xFF) << 16) |
                                ((response[9] & 0xFF) << 8) |
                                (response[10] & 0xFF);

                float value = Float.intBitsToFloat(bits);
                return value;

            } else if (quanity == 1) {
                short value =
                        (short) (((response[9] & 0xFF) << 8) |
                                (response[10] & 0xFF));

                return value;
            } else {

                return -1;
            }
        }
        else {
            if (quanity == 2) {
                int bits =
                        ((response[12] & 0xFF) << 24) |
                                ((response[11] & 0xFF) << 16) |
                                ((response[10] & 0xFF) << 8) |
                                (response[9] & 0xFF);

                float value = Float.intBitsToFloat(bits);
                return value;

            } else if (quanity == 1) {
                short value =
                        (short) (((response[9] & 0xFF) << 8) |
                                (response[10] & 0xFF));

                return value;
            } else {

                return -1;
            }
        }
    }
}
