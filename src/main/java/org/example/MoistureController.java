package org.example;

import com.pi4j.context.Context;
import com.pi4j.io.gpio.digital.DigitalInput;
import com.pi4j.io.gpio.digital.DigitalInputConfig;
import com.pi4j.io.gpio.digital.PullResistance;

public class MoistureController {
    private static final int MOISTURE_CONTROLLER_PIN = 2;
    private Context pi4j;

    MoistureController(Context context) {
        pi4j = context;
    }

    public DigitalInput createReader(Context pi4j) {
        DigitalInputConfig config = DigitalInput.newConfigBuilder(pi4j)
                .id("moisture-controller-input")
                .address(MOISTURE_CONTROLLER_PIN)
                .pull(PullResistance.PULL_UP)
                .name("MOISTURE-CONTROLLER-INPUT")
                .build();

        return pi4j.din().create(config);
    }
}
