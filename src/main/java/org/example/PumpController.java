package org.example;

import com.diozero.api.DigitalOutputDevice;
import com.diozero.util.SleepUtil;

public class PumpController {
    private static final int PUMP_PIN = 4;
    private static final int PUMP_TIME_MS = 2000;
    private final DigitalOutputDevice pump;

    PumpController() {
        pump = new DigitalOutputDevice(PUMP_PIN);
    }

    public void run() {
        start();
        SleepUtil.sleepMillis(PUMP_TIME_MS);
        stop();
    }

    private void start() {
        System.out.println("Activating pump");
        pump.on();
        System.out.println("Pump has been activated.");
    }

    private void stop() {
        System.out.println("Deactivating pump");
        //pumpController.low();
        pump.off();
        System.out.println("Pump has been deactivated." );
    }
}
