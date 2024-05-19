package org.example;

import com.diozero.api.DigitalOutputDevice;
import com.diozero.util.SleepUtil;

public class PumpController {
    private static final int PUMP_PIN = 4;
    private static final int PUMP_TIME_MS = 60000;
    private static final int MAX_RUN_COUNT = 12;
    private final DigitalOutputDevice pump;

    public PumpController() {
        pump = new DigitalOutputDevice(PUMP_PIN);
    }

    public boolean canRun() {
        return StateStorage.getRunCount() < MAX_RUN_COUNT;
    }

    public void run() {
        StateStorage.incrementRunCount();
        StateStorage.setLastRunDate();
        start();
        SleepUtil.sleepMillis(PUMP_TIME_MS);
        stop();
    }

    private void start() {
        System.out.println("Activating pump (" + StateStorage.getRunCount() + ")");
        pump.on();
        //System.out.println("Pump has been activated.");
    }

    private void stop() {
        System.out.println("Deactivating pump");
        pump.off();
        //System.out.println("Pump has been deactivated." );
    }
}
