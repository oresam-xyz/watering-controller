package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/controller")
public class WateringController {

    public static final Scheduler scheduler = new Scheduler();

    // returns the current state of the watering system 
    @GetMapping("/state")
    public String getState() {
        return "Runs: " + StateStorage.getRunCount()
                + "\n Last check: " + StateStorage.getLastCheckDate()
                + "\n Last run: " + StateStorage.getLastRunDate();
    }

    // resets the state of the watering controller after refill 
    @PostMapping("/reset")
    public String resetState() {
        StateStorage.setRunCount(0);
        return "Run count reset";
    }

    // trigger the watering system controller
    @PostMapping("/trigger")
    public String triggerController() {
        scheduler.checkAndRun();
        return "Scheduler triggered";
    }
}