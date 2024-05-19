package org.example;

import com.diozero.api.*;
import com.diozero.api.function.DeviceEventConsumer;

public class MoistureController {
    private static final int MOISTURE_CONTROLLER_ANALOG_PIN = 17;
    private static final int MOISTURE_CONTROLLER_DIGITAL_PIN = 27;

    private final AnalogInputDevice analogMoisture;
    private final DigitalInputDevice digitalMoisture;

    public MoistureController() {
        // The raspberry pi cannot use analog input, so this try always fails
        AnalogInputDevice analogMoistureTemp;
        try {
            analogMoistureTemp = new AnalogInputDevice(MOISTURE_CONTROLLER_ANALOG_PIN);
        } catch (RuntimeIOException ex) {
            analogMoistureTemp = null;
            System.err.println("Error adding analog moisture sensor: " + ex);
        }
        analogMoisture = analogMoistureTemp;

        digitalMoisture = new DigitalInputDevice(MOISTURE_CONTROLLER_DIGITAL_PIN);
    }

    public boolean isDry() {
        return digitalMoisture.isActive();
    }

    public void addDebugListeners() {

        if (analogMoisture != null) {
            analogMoisture.addListener(analogInputEvent -> System.out.println("Analog value change: scaled: " + analogInputEvent.getScaledValue()
                    + "; unscaled: " + analogInputEvent.getUnscaledValue() + "; " + analogInputEvent));
        }

        digitalMoisture.addListener(digitalInputEvent -> System.out.println("Digital value change: value: " + digitalInputEvent.getValue()
                + "; active: " + digitalInputEvent.isActive() + "; " + digitalInputEvent));
    }

    public void addAnalogListener(DeviceEventConsumer<AnalogInputEvent> listener) {
        if (analogMoisture != null) {
            analogMoisture.addListener(listener);
        }
    }

    public void addDigitalListener(DeviceEventConsumer<DigitalInputEvent> listener) {
        digitalMoisture.addListener(listener);
    }
}
