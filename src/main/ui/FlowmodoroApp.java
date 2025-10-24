package ui;

import model.Timer;
import model.TimerLog;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Flowmodoro application
// This app is based off of: https://github.students.cs.ubc.ca/CPSC210/TellerApp for its scanner and menu implimentation
// Credits to the respective authors
@ExcludeFromJacocoGeneratedReport
public class FlowmodoroApp {
    private static final String JSON_STORE = "./data/timerlog.json";
    private Timer timer;
    private TimerLog log;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the flowmodoro application
    public FlowmodoroApp() throws FileNotFoundException  {
        init();
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runApp() {
        boolean keepGoing = true;
        String command = null;

        while (keepGoing) {
            timer = new Timer();
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
                System.out.println("\nWould you like to save your timers to file?");
                
                String selection = ""; // force entry into loop
                while (!(selection.equals("y") || selection.equals("n"))) {
                    System.out.println("Press \"y\" for yes");
                    System.out.println("Press \"n\" for no");
                    selection = input.next();
                    selection = selection.toLowerCase();
                }

                if (selection.equals("y")) {
                    exportTimerLog();
                }
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        switch (command) {
            case "s":
                startWorkTimer();
                break;
            case "v":
                viewTimerHistory();
                break;
            case "r":
                removeTimerFromHistory();
                break;
            case "t":
                viewStatistics();
                break;
            case "l":
                loadTimerLog();
                break;
            default:
                System.out.println("Selection not valid...");
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes timerlog and scanner
    private void init() throws FileNotFoundException {
        log = new TimerLog();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\ts -> Start Work Timer");
        System.out.println("\tv -> View Timer History");
        System.out.println("\tr -> Remove a Timer from History");
        System.out.println("\tt -> View Statistics");
        System.out.println("\tl -> Load Timers");
        System.out.println("\tq -> Quit");
    }

    // MODIFIES: this
    // EFFECTS: starts the workTimer and lets user stop the timer or discard it and
    // exit to main menu
    private void startWorkTimer() {
        timer.startWork();
        System.out.println("\tTimer has been started");

        String selection = ""; // force entry into loop

        while (!(selection.equals("s") || selection.equals("m"))) {
            System.out.println("Press \"s\" to stop work timer (starts rest automatically)");
            System.out.println("Press \"m\" for main menu");
            selection = input.next();
            selection = selection.toLowerCase();
        }

        if (selection.equals("s")) {
            stopWorkTimer();
        }
    }

    // REQUIRES: timer.startWork() must have been called
    // MODIFIES: this
    // EFFECTS: stops the workTimer, starts break timer, notifies user when break is
    // over lets user confirm when they are off break or discard the timer and exit
    // to
    // the main menu
    private void stopWorkTimer() {
        String time = timer.stopWork();
        System.out.println("\tTimer has been stopped");
        System.out.println("\tYou have worked for " + time);

        System.out.println("\tYour calculated break time is " + timer.convert(timer.getBreakLength())
                + ", I'll notify you when its time to get back to work. Enjoy your break :)");

        try {
            Thread.sleep(timer.getBreakLength() * 1000);
            System.out.println("=== BREAK TIME OVER ===");
        } catch (Exception e) {
            System.out.println("Something went wrong with the break time, sorry I couldn't notify you :()");
        }

        System.out.println("\t Please choose an option:");
        String selection = ""; // force entry into loop

        while (!(selection.equals("s") || selection.equals("m"))) {
            System.out.println("Press \"s\" to stop Break Timer");
            System.out.println("Press \"m\" for main menu");
            selection = input.next();
            selection = selection.toLowerCase();
        }

        if (selection.equals("s")) {
            stopBreakTimer();
        }
    }

    // REQUIRES: timer.stopWork() must have been called
    // MODIFIES: this
    // EFFECTS: stops the break Timer and lets user add it to a history log of
    // timers if they wish or exit to main menu
    private void stopBreakTimer() {
        String time = timer.stopBreak();
        System.out.println("\tCongratuations you have completed a Flowmodoro Cycle");
        System.out.println("\tYou were on break for " + time);
        System.out.println("\tWould you like to add this timer to the history log?");

        String selection = ""; // force entry into loop

        while (!(selection.equals("y") || selection.equals("n"))) {
            System.out.println("Press \"y\" for yes");
            System.out.println("Press \"n\" for no");
            selection = input.next();
            selection = selection.toLowerCase();
        }

        if (selection.equals("y")) {
            log.add(timer);
        }
    }

    // MODIFIES: this
    // EFFECTS: displays a list of all the timers
    private void viewTimerHistory() {

        if (log.getLog().isEmpty()) {
            System.out.println("\nNo timers in history.");
        } else {
            System.out.println("\n=== TIMER HISTORY ===");
            int index = 1;
            for (Timer t : log.getLog()) {
                System.out.println(index++ + ". Work: " + t.convert(t.getWorkLength()) + " | Break: "
                        + t.convert(t.getBreakLength()));
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: prints a list of timers and lets user delete one
    private void removeTimerFromHistory() {

        viewTimerHistory();

        if (log.getLog().isEmpty()) {
            return;
        }

        System.out.println("\tEnter the number of the timer you would like to remove");

        int selection = 0;
        try {
            selection = input.nextInt();
        } catch (Exception e) {
            System.out.println("Please only enter a number");
            return;
        }

        try {
            log.remove(log.getLog().remove(selection - 1));
        } catch (Exception e) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("\tRemoved timer");
    }

    // MODIFIES: this
    // EFFECTS: Returns useful stats from the TimerLog class
    private void viewStatistics() {
        if (log.getLog().isEmpty()) {
            System.out.println("No timers in history to calculate statistics.");
            return;
        }

        log.calculateStats();
        System.out.println("\n=== STATISTICS ===");
        System.out.println("Total completed sessions: " + log.getLog().size());
        System.out.println("Total work time: " + log.getTotalWork() + " seconds");
        System.out.println("Total break time: " + log.getTotalBreak() + " seconds");
        System.out.printf("Average work time: %.2f seconds%n", log.getAvgWork());
        System.out.printf("Average break time: %.2f seconds%n", log.getAvgBreak());
    }

    // EFFECTS: saves the log to file
    private void exportTimerLog() {
        try {
            log.calculateStats();
            jsonWriter.open();
            jsonWriter.write(log);
            jsonWriter.close();
            System.out.println("Timers saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads log from file
    private void loadTimerLog() {
        try {
            log = jsonReader.read();
            System.out.println("Timers loaded  from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
