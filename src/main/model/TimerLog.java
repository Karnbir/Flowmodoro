package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;
import java.util.ArrayList;

/**
 * Maintains a list of timers.
 * Calculates statistics based off the timers in the list.
 * It also supports saving its full 
 * state as a JSON object for data persistence.
 */
public class TimerLog implements Writable {
    ArrayList<Timer> log;
    private double avgWork;
    private long totalWork;
    private double avgBreak;
    private long totalBreak;

    //Modifies: this
    //Effects: Creates an empty list called log where we will add completed timers
    public TimerLog() { 
        log = new ArrayList<Timer>();
        totalWork = 0;
        totalBreak = 0;
        avgWork = 0;
        avgBreak = 0;
    }

    //Requires: t.getCompleted() to be true
    //Modifies: this
    //Effects: adds timer to the list of timers
    public void add(Timer t) {
        log.add(t);
        EventLog.getInstance().logEvent(new Event("Timer added to log"));
    }

    //Modifies: this
    //Effects: removes a timer object from the log list
    public void remove(Timer t) {
        log.remove(t);
    }

    // Modifies: this
    // Effects: calculates statistics based off the timer log and saves them as fields
    public void calculateStats() {
        if (log.isEmpty()) {
            avgBreak = 0;
            avgWork = 0;
            totalWork = 0;
            totalBreak = 0;
            return;
        }
        
        totalWork = 0;
        totalBreak = 0;
        for (Timer t : log) {
            totalWork += t.getWorkLength();
            totalBreak += t.getBreakLength();
        }

        int count = log.size();
        avgWork = totalWork / (double) count;
        avgBreak = totalBreak / (double) count;
        EventLog.getInstance().logEvent(new Event("Statistics were calculated"));
    }

    public long getTotalWork() {
        return totalWork;
    }

    public long getTotalBreak() {
        return totalBreak;
    }

    public double getAvgWork() {
        return avgWork;
    }

    public double getAvgBreak() {
        return avgBreak;
    }


    public ArrayList<Timer> getLog() {
        return log;
    }
    
    //Effects: saves full state of TimerLog as JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("totalWork", totalWork);
        json.put("totalBreak", totalBreak);
        json.put("avgWork", avgWork);
        json.put("avgBreak", avgBreak);
        json.put("Timers", timersToJson());
        return json;
    }

    // EFFECTS: returns timers in this timerlog as a JSON array
    private JSONArray timersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Timer t : log) {
            jsonArray.put(t.toJson());
        }

        return jsonArray;
    }
}


