package model;

public class Timer implements Runnable{
    int seconds;
    private volatile boolean completed;
    int workLength;
    double breakLength;

    //Effects: sets seconds, workLength, and breakLength to 0, and completed to false,
    public Timer() {
        //stub
    }

    //Modifies: this
    //Effects: Starts clock ticking
    public void startWork() {
        //stub
    };

    //Modifies: this
    //Effects: Stops clock ticking, and starts a breakTimer
    public void stopWork() {
        //stub
    }

    //Modifies: this
    //Effects: Stops the breakTimer, and completes the timer
    public void stopBreak() {
        //stub
    }

    public boolean getCompleted() {
        return false; //stub
    }

    public int getSeconds() {
        return 0; //stub
    }


    public int getWorkLength() {
        return 0; //stub
    }

    public int getBreakLength() {
        return 0; //stub
    }

    @Override
    public void run() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'run'");
    }
}

