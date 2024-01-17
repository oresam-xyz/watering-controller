package org.example;

import com.diozero.api.AnalogInputEvent;

public class Main {
    public static final int MOISTURE_MIN = 600;

    public static final int MAX_EVENT_TIME = 100000000;
    private static final MoistureController moistureController = new MoistureController();
    private static final PumpController pumpController = new PumpController();

    public static void main(String[] args) {

        addMoistureListeners();

        pumpController.run();
    }

    private static void addMoistureListeners() {
        moistureController.addAnalogListener(Main::readMoisture);

        moistureController.addDigitalListener(digitalInputEvent -> {
            if (System.nanoTime() - digitalInputEvent.getNanoTime() > MAX_EVENT_TIME) {
                System.out.println("Ignoring digital input, too old (" + (System.nanoTime() - digitalInputEvent.getNanoTime()) + ")");
                return;
            }

            System.out.println("Digital input: " + digitalInputEvent.isActive());
            if (digitalInputEvent.isActive()) {
                pumpController.run();
            }
        });
    }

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

        pumpController.run();
    }
}
