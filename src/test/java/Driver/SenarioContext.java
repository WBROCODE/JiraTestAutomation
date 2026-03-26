package Driver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SenarioContext {
    //This Clas if for you if you want to reuse step from another stepfile, put it in to the hashmap instead of a private
    //instance field
    // Shared key-value store for data that needs to move between hooks and step classes.
    private Map<String, Object> data = new HashMap<>();

    //Initlized the default admin account
    public SenarioContext(){
        Map<String, String> envFileValues = readLocalEnvFile();
        this.set("d_user", readEnvValue(envFileValues, "JIRA_ADMIN_USER", "test"));
        this.set("d_pass", readEnvValue(envFileValues, "JIRA_ADMIN_PASS", "test"));
    }

    private Map<String, String> readLocalEnvFile() {
        Map<String, String> values = new HashMap<>();
        Path envPath = Paths.get(".env");
        if (!Files.exists(envPath)) {
            return values;
        }

        try {
            List<String> lines = Files.readAllLines(envPath);
            for (String rawLine : lines) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                int separatorIndex = line.indexOf('=');
                if (separatorIndex <= 0) {
                    continue;
                }

                String key = line.substring(0, separatorIndex).trim();
                String value = line.substring(separatorIndex + 1).trim();
                values.put(key, stripQuotes(value));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read .env file", e);
        }

        return values;
    }

    private String readEnvValue(Map<String, String> envFileValues, String envName, String defaultValue) {
        String value = System.getenv(envName);
        if (value == null || value.trim().isEmpty()) {
            value = envFileValues.get(envName);
        }
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        return value;
    }

    private String stripQuotes(String value) {
        if (value.length() >= 2) {
            boolean doubleQuoted = value.startsWith("\"") && value.endsWith("\"");
            boolean singleQuoted = value.startsWith("'") && value.endsWith("'");
            if (doubleQuoted || singleQuoted) {
                return value.substring(1, value.length() - 1);
            }
        }
        return value;
    }

    // Save a value in the scenario context under the supplied key.
    public <T> void set(String key, T value) {
        data.put(key, value);
    }

    // Read a value from the scenario context and cast it to the requested type.
    public <T> T get(String key) {
        return (T) data.get(key);
    }
}
