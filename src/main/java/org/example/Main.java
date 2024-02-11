package org.example;

import com.diozero.api.AnalogInputEvent;
import com.diozero.util.Diozero;

public class Main {
    public static final int MOISTURE_MIN = 600;

    public static final int MAX_EVENT_TIME = 100000000;
    public static final MoistureController moistureController = new MoistureController();
    public static final PumpController pumpController = new PumpController();
    public static final Scheduler scheduler = new Scheduler();

    public static void main(String[] args) {

        //moistureController.addDebugListeners();

        //addMoistureListeners();

        // Run the scheduler for the daily watering check
        scheduler.runScheduler();

        Diozero.shutdown();
    }

    private static void addMoistureListeners() {
        moistureController.addAnalogListener(Main::readMoisture);

        moistureController.addDigitalListener(digitalInputEvent -> {
            if (System.nanoTime() - digitalInputEvent.getNanoTime() > MAX_EVENT_TIME) {
                System.out.println("Ignoring digital input, too old (" + (System.nanoTime() - digitalInputEvent.getNanoTime()) + ")");
                return;
            }

            System.out.println("Digital input: " + digitalInputEvent.isActive());
//            if (digitalInputEvent.isActive()) {
//                pumpController.run();
//            }
        });
    }

    // The raspberry pi cannot use analog input, so this method will never be used
    private static void readMoisture(AnalogInputEvent analogInputEvent) {
        float moistureValue = analogInputEvent.getScaledValue();

        if (System.nanoTime() - analogInputEvent.getNanoTime() > MAX_EVENT_TIME) {
            System.out.println("Ignoring analog input, too old");
            return;
        }

        if (moistureValue > MOISTURE_MIN) {
            System.out.println("Analog input: moistureValue > MOISTURE_MIN (" + moistureValue + " > " + MOISTURE_MIN
                    + "); not turning on pump");
            return;
        }

        System.out.println("Analog input: moistureValue <= MOISTURE_MIN (" + moistureValue + " <= " + MOISTURE_MIN
                + "); turning on pump");

        //pumpController.run();
    }
}
