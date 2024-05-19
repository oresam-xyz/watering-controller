package org.example;

import com.diozero.util.Diozero;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WateringControllerApplication {

    public static final Scheduler scheduler = new Scheduler();

    public static void main(String[] args) {
        SpringApplication.run(WateringControllerApplication.class, args);
        // Run the scheduler for the daily watering check
        scheduler.runScheduler();

        Diozero.shutdown();
    }
}
