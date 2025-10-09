package model;

import java.util.ArrayList;

public class TimerLog {
    ArrayList<Timer> log;

    //Modifies: this
    //Effects: Creates a list called log where we will add completed timers
    public TimerLog(){
        //stub
    }

    //Requires: t.getCompleted() to be true
    //Modifies: this
    //Effects: adds timer to the list of timers
    public void add(Timer t) {}

    //Effects: Prints all of the completed timers with statistics at the bottom
    public void viewLog() {
        //stub
    }


    //Modifies: this
    //Effects: removes a timer object from the log list
    public void remove(Timer t) {
        //stub
    }

}
