package persistence;

import model.Timer;
import model.TimerLog;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;


// Represents a reader that reads TimerLog from JSON data stored in file
// Credit: This class is a modified version of JsonReader from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads TimerLog from file and returns it;
    // throws IOException if an error occurs reading data from file
    public TimerLog read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseTimerLog(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses TimerLog from JSON object and returns it
    private TimerLog parseTimerLog(JSONObject jsonObject) {
        TimerLog tr = new TimerLog();
        addTimers(tr, jsonObject);
        tr.calculateStats(); //populate stats fields with timers from JSON
        return tr;
    }

    // MODIFIES: tl
    // EFFECTS: parses Timers from JSON object and adds them to TimerLog
    private void addTimers(TimerLog tl, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("Timers");
        for (Object json : jsonArray) {
            JSONObject nextTimer = (JSONObject) json;
            addTimer(tl, nextTimer);
        }
    }

    // MODIFIES: tl
    // EFFECTS: parses timer from JSON object and adds it to TimerLog
    private void addTimer(TimerLog tl, JSONObject jsonObject) {
        long workLength = jsonObject.getLong("workLength");
        long breakLength = jsonObject.getLong("breakLength");
        Timer t = new Timer(workLength,breakLength);
        tl.add(t);
    }
}
