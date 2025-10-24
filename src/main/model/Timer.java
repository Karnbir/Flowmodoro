package model;

import org.json.JSONObject;
import persistence.Writable;

/**
 * Represents a timer that tracks work and break durations.
 * The timer records when work starts and stops, automatically calculates 
 * a proportional break length, and allows both work and break times to be 
 * converted into a human-readable format. It also supports saving its full 
 * state as a JSON object for data persistence.
 */
public class Timer implements Writable {
    private long offset;
    private long workLength;
    private long breakLength;
    private boolean completed;

    //Effects: sets seconds, workLength, and breakLength to 0, and 
    //completed, running, and countdown to false,
    public Timer() {
        workLength = 0;
        breakLength = 0;
        completed = false;
    }

    //Modifies: this
    //Effects: allows you to manually construct a timer, should only be used for persistence
    public Timer(long workLength,long breakLength) {
        this.workLength = workLength;
        this.breakLength = breakLength;
        completed = true;
    }

    //Modifies: this
    //Effects: Gets the current time to calculate time elasped
    public void startWork() {
        offset = System.currentTimeMillis();
    }

    //Modifies: this
    //Effects: Stops clock ticking, and calls breakTimer
    public String stopWork() {
        workLength = (System.currentTimeMillis() - offset) / 1000; //get seconds elasaped
        startBreak();
        return convert(workLength);
    }

    //Modifies: this
    //Effects: sets timer into countdown mode and starts a planned countdown timer
    private void startBreak() {
        breakLength = workLength / 3; //calculated break length
        offset = System.currentTimeMillis();
    }

    //Modifies: this
    //Effects: Stops the breakTimer, and completes the timer
    public String stopBreak() {
        breakLength = (System.currentTimeMillis() - offset) / 1000; //get actual break time in seconds
        completed = true;
        return convert(breakLength);
    }

    //Modifies: this
    //Effects: converts seconds to a hours,minutes and seconds string:
    public String convert(long timeInSeconds) {
        if (timeInSeconds < 0) {
            return "Error: Invalid time";
        }
        String time = "";

        long hours = timeInSeconds / 3600;
        long minutes = (timeInSeconds % 3600) / 60;
        long seconds = timeInSeconds % 60;


        if (hours > 0) {
            time += (hours + " hour" + (hours > 1 ? "s " : " "));
        }
        if (minutes > 0) {
            time += (minutes + " minute" + (minutes > 1 ? "s " : " "));
        }
        if (seconds > 0 || (hours == 0 && minutes == 0)) {
            time += (seconds + " second" + (seconds > 1 ? "s " : " "));
        }
        
        return time;
    }

    //Effects: saves full state of timer as JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("workLength", workLength);
        json.put("breakLength", breakLength);
        json.put("completed", completed);
        return json;
    }


    public boolean getCompleted() {
        return completed;
    }

    public long getWorkLength() {
        return workLength; 
    }

    public long getBreakLength() {
        return breakLength;
    }

}

