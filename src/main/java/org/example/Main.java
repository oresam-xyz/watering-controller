package org.example;

import com.pi4j.Pi4J;
import com.pi4j.context.Context;
import com.pi4j.io.gpio.digital.DigitalInput;
import com.pi4j.io.gpio.digital.DigitalOutput;
import com.pi4j.io.gpio.digital.DigitalStateChangeEvent;

public class Main {
    public static final int MOISTURE_MIN = 0;
    private static final Context pi4j = Pi4J.newAutoContext();
    private static final MoistureController moistureController = new MoistureController(pi4j);
    private static final PumpController pumpController = new PumpController(pi4j);

    public static void main(String[] args) {
//        DigitalInput moistureReader  = moistureController.createReader(pi4j);
//
//        moistureReader.addListener(e -> {
//            System.out.println(e);
//            readMoisture(e);
//        });

        pumpController.run();
    }

    private static void readMoisture(DigitalStateChangeEvent e) {
        int moistureValue = 0; // set this to the output of the reading

        if (moistureValue > MOISTURE_MIN) {
            return;
        }

        pumpController.run();
    }
}