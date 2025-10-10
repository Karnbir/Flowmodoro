package model;

public class Timer {
    private long offset;
    private long duration;
    private long workLength;
    private long breakLength;
    boolean completed;

    //Effects: sets seconds, workLength, and breakLength to 0, and 
    //completed, running, and countdown to false,
    public Timer() {
        completed = false;
        workLength = 0;
        breakLength = 0;
    }

    //Modifies: this
    //Effects: Gets the current time to calculate time elasped
    public void startWork() {
        offset = System.currentTimeMillis();
    }

    //Modifies: this
    //Effects: Stops clock ticking, and calls breakTimer
    public void stopWork() {
        duration = (System.currentTimeMillis() - offset) / 1000; //get seconds elasaped
        workLength = duration;
        startBreak();
    }

    //Modifies: this
    //Effects: sets timer into countdown mode and starts a planned countdown timer
    private void startBreak() {
        breakLength = workLength / 3; //calculated break length
        offset = System.currentTimeMillis();
    }

    //Modifies: this
    //Effects: Stops the breakTimer, and completes the timer
    public void stopBreak() {
        breakLength = (System.currentTimeMillis() - offset) / 1000; //get actual break time in seconds
        completed = true;
    }

    public boolean getCompleted() {
        return completed;
    }

    public long getDuration() {
        return duration;
    }


    public long getWorkLength() {
        return workLength; 
    }

    public long getBreakLength() {
        return breakLength;
    }

}

