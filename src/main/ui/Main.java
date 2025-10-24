package ui;

import java.io.FileNotFoundException;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

//Class to run FlowmodoroApp
@ExcludeFromJacocoGeneratedReport
public class Main {
    public static void main(String[] args) {
        try {
            new FlowmodoroApp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}
