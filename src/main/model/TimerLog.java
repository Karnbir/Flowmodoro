package model;

import java.util.ArrayList;

public class TimerLog {
    ArrayList<Timer> log;

    //Modifies: this
    //Effects: Creates an empty list called log where we will add completed timers
    public TimerLog(){
        log = new ArrayList<Timer>();
    }

    //Requires: t.getCompleted() to be true
    //Modifies: this
    //Effects: adds timer to the list of timers
    public void add(Timer t) {
        log.add(t);
    }

    public ArrayList<Timer> getLog() {
        return log;
    }


    //Modifies: this
    //Effects: removes a timer object from the log list
    public void remove(Timer t) {
        log.remove(t);
    }

}
