package org.example;

import com.pi4j.Pi4J;
import com.pi4j.context.Context;
import com.pi4j.io.gpio.digital.DigitalOutput;
import com.pi4j.io.gpio.digital.DigitalOutputConfig;
import com.pi4j.io.gpio.digital.DigitalState;

public class PumpController {
    private static final int PUMP_PIN = 2;

    public static void main() {
        Context pi4j = Pi4J.newAutoContext();

        DigitalOutputConfig pumpControllerConfig = DigitalOutput.newConfigBuilder(pi4j)
                .id("pump-controller")
                .address(PUMP_PIN)
                .shutdown(DigitalState.LOW)
                .initial(DigitalState.LOW)
                .provider("pigpio-digital-output")
                .build();

        DigitalOutput pumpController = pi4j.create(pumpControllerConfig);

        try {
            pumpController.high();
            Thread.sleep(1000);
            pumpController.low();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
