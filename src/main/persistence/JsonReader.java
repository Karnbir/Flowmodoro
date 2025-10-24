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
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return "";
    }

    // EFFECTS: parses TimerLog from JSON object and returns it
    private TimerLog parseTimerLog(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: tl
    // EFFECTS: parses Timers from JSON object and adds them to TimerLog
    private void addThingies(TimerLog tl, JSONObject jsonObject) {}

    // MODIFIES: tl
    // EFFECTS: parses timer from JSON object and adds it to TimerLog
    private void addThingy() {}
}
