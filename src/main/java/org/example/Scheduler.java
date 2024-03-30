package org.example;

import java.time.Instant;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

public class Scheduler {

    private static final Duration MAX_PERIOD_WITHOUT_WATERING = Duration.ofDays(5);
    private static final Duration MIN_PERIOD_BETWEEN_WATERING = Duration.ofHours(70);

    public void runScheduler() {
        StateStorage.load();

        // If it has been more than a day since the last run, then check
        if (StateStorage.getLastCheckDate().until(Instant.now(), ChronoUnit.DAYS) >= 1) {
            checkAndRun();
        }

        while (true) {
            long timeMillis = getMsToNextCheck();

            if (timeMillis > 0) {
                try {
                    //noinspection BusyWait
                    Thread.sleep(timeMillis);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

            checkAndRun();
        }
    }

    private static long getMsToNextCheck() {
        Calendar now = Calendar.getInstance();

        Calendar deadline = Calendar.getInstance();
        deadline.set(Calendar.HOUR_OF_DAY, 18);
        deadline.set(Calendar.MINUTE, 35);
        deadline.set(Calendar.SECOND, 0);
        deadline.set(Calendar.MILLISECOND, 0);

        if (deadline.before(now)) {
            deadline.add(Calendar.DAY_OF_MONTH, 1);
        }

        return deadline.getTimeInMillis() - now.getTimeInMillis();
    }

    private void checkAndRun() {
        System.out.println("Checking moisture...");

        boolean shouldRun = shouldRun();
        StateStorage.setLastCheckDate();

        if (shouldRun) {
            Main.pumpController.run();
        }
    }

    private boolean shouldRun() {
        StateStorage.load();

        if (Main.moistureController.isDry()) {

            if (StateStorage.getLastRunDate().plus(MIN_PERIOD_BETWEEN_WATERING).isBefore(Instant.now())) {

                if (Main.pumpController.canRun()) {
                    System.out.println("Moisture result: Watered; Reason: Sensor");
                    return true;

                } else {
                    System.out.println("Moisture result: Skipped; Reason: Max_runs!");
                    return false;
                }
            } else {
                System.out.println("Moisture result: Skipped; Reason: Min_days");
                return false;
            }
        }

        if (StateStorage.getLastRunDate().plus(MAX_PERIOD_WITHOUT_WATERING).isBefore(Instant.now())) {

            if (Main.pumpController.canRun()) {
                System.out.println("Moisture result: Watered; Reason: Max_days");
                return true;

            } else {
                System.out.println("Moisture result: Skipped; Reason: Max_runs");
                return false;
            }
        }

        System.out.println("Moisture result: Skipped; Reason: Sensor");
        return false;
    }
}
