package org.example;

import com.pi4j.context.Context;
import com.pi4j.io.gpio.digital.DigitalOutput;
import com.pi4j.io.gpio.digital.DigitalOutputConfig;
import com.pi4j.io.gpio.digital.DigitalState;

public class PumpController {
    private static final int PUMP_PIN = 2;
    private static final int PUMP_TIME_MS = 1000;
    private Context pi4j;
    private final DigitalOutputConfig pumpControllerConfig;
    DigitalOutput pumpController;

    PumpController(Context context) {
        pi4j = context;

        pumpControllerConfig = DigitalOutput.newConfigBuilder(pi4j)
                .id("pump-controller")
                .address(PUMP_PIN)
                .shutdown(DigitalState.LOW)
                .initial(DigitalState.LOW)
                .provider("pigpio-digital-output")
                .build();

        pumpController = pi4j.create(pumpControllerConfig);
    }

    public void run() {
        try {
            start();
            Thread.sleep(PUMP_TIME_MS);
            stop();
        } catch (InterruptedException e) {
            System.out.println("Could not run pump: " + e.toString());
        }
    }

    private void start() {
        System.out.println("Activating pump");
        pumpController.high();
        System.out.println("Pump has been activated.");
    }

    private void stop() {
        System.out.println("Deactivating pump");
        pumpController.low();
        System.out.println("Pump has been deactivated." );
    }
}
