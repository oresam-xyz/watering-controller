package org.example;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.representer.Representer;

import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class StateStorage {
    private Instant lastRunDate = Instant.ofEpochMilli(0);
    private Instant lastCheckDate = Instant.ofEpochMilli(0);
    public int runCount;

    @SuppressWarnings("unused") // Used for serialization
    public void setLastRunDate(Date date) {
        lastRunDate = date.toInstant();
    }
    @SuppressWarnings("unused") // Used for serialization
    public void setLastCheckDate(Date date) {
        lastCheckDate = date.toInstant();
    }


    private static StateStorage inst = new StateStorage();
    private static final Path path = Paths.get("state.yaml");
    private static final Yaml yaml;

    static {
        LoaderOptions loaderOptions = new LoaderOptions();
        loaderOptions.setTagInspector(tag -> tag.matches(StateStorage.class));

        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);

        yaml = new Yaml(new Constructor(loaderOptions), new Representer(dumperOptions));
    }

    private StateStorage() {
    }

    public static void load() {
        try (InputStream inputStream = Files.newInputStream(path)) {

            inst = yaml.loadAs(inputStream, StateStorage.class);

        } catch (Throwable ex) {
            System.err.println("Error when loading state: " + ex);
        }
    }

    public static void saveChanges() {
        try {
            Map<String, Object> state = new HashMap<>();
            state.put("lastRunDate", Date.from(inst.lastRunDate));
            state.put("lastCheckDate", Date.from(inst.lastCheckDate));
            state.put("runCount", inst.runCount);
            yaml.dump(state, new FileWriter(path.toFile()));

        } catch (IOException ex) {
            System.err.println("Could not save state: " + ex);
        }
    }

    public static Instant getLastRunDate() {
        return inst.lastRunDate;
    }

    public static void setLastRunDate() {
        setLastRunDate(Instant.now());
    }

    public static void setLastRunDate(Instant lastRunDate) {
        inst.lastRunDate = lastRunDate;
        saveChanges();
    }

    public static Instant getLastCheckDate() {
        return inst.lastCheckDate;
    }

    public static void setLastCheckDate() {
        setLastCheckDate(Instant.now());
    }

    public static void setLastCheckDate(Instant lastCheckDate) {
        inst.lastCheckDate = lastCheckDate;
        saveChanges();
    }

    public static int getRunCount() {
        return inst.runCount;
    }

    public static void setRunCount(int runCount) {
        inst.runCount = runCount;
        saveChanges();
    }

    public static void incrementRunCount() {
        incrementRunCount(1);
    }

    public static void incrementRunCount(int runCount) {
        inst.runCount += runCount;
        saveChanges();
    }
}
