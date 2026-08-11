package com.InternProject.modbus;

import org.springframework.stereotype.Component;


@Component
public class ModbusReadRegister {
    public float readResponse(byte[] response, int quanity) {

        if (quanity == 2) {

            int bits =
                    ((response[9] & 0xFF) << 24) |
                            ((response[10] & 0xFF) << 16) |
                            ((response[11] & 0xFF) << 8) |
                            (response[12] & 0xFF);

            float value = Float.intBitsToFloat(bits);
            return value;

        } else {
            short value =
                    (short) (((response[9] & 0xFF) << 8) |
                            (response[10] & 0xFF));

            return value;
        }
    }
}
