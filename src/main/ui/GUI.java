package ui;

import model.Event;
import model.EventLog;
import model.Timer;
import model.TimerLog;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractButton;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Flowmodoro application with GUI
@ExcludeFromJacocoGeneratedReport
// This class is a JavaSwing implimentation of Flowmodoro
public class GUI {
    private static final String JSON_STORE = "./data/timerlog.json";
    private Timer timer;
    private TimerLog log;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JFrame frame;
    private JLabel timerLabel;
    private JLabel logoLabel;
    private JPanel buttonPanel;
    private List<JCheckBox> checkBoxes;
    private JButton startButton;
    private JButton viewButton;
    private javax.swing.Timer swingTimer;
    private long startTime;

    // EFFECTS: runs the flowmodoro application
    public GUI() throws FileNotFoundException {
        init();
        loadScreen();
    }

    // MODIFIES: this
    // EFFECTS: lets you save the timers to a json file
    private void saveApp() {
        frame = createSaveFrame();
        addSaveWindowListener(frame);

        JLabel mainLabel = new JLabel("Save Timers to File?", SwingConstants.CENTER);
        changeLogo("flow");
        JPanel buttonPanel = createSaveButtons(frame);

        frame.setLayout(new BorderLayout());
        frame.add(logoLabel, BorderLayout.NORTH);
        frame.add(mainLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: helper for saveApp() to print Eventlog on exit
    private void addSaveWindowListener(JFrame frame) {
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                System.out.println("Window closed");
                for (Event ev : EventLog.getInstance()) {
                    System.out.println(ev);
                }
                System.exit(0);
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: helper for saveApp() to create buttons to pass checkstyle
    private JPanel createSaveButtons(JFrame frame) {
        JButton yesButton = new JButton("Yes");
        JButton noButton = new JButton("No");

        yesButton.addActionListener(e -> {
            exportTimerLog();
            frame.dispose();
        });

        noButton.addActionListener(e -> frame.dispose());

        JPanel panel = new JPanel();
        panel.add(yesButton);
        panel.add(noButton);
        return panel;
    }

    // MODIFIES: this
    // EFFECTS: helper for saveApp() to create the JFrame and pass checkstyle
    private JFrame createSaveFrame() {
        JFrame f = new JFrame("Flowmodoro App");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 200);
        return f;
    }

    // MODIFIES: this
    // EFFECTS: lets you load the timers from disk (json file)
    private void loadScreen() {
        frame = new JFrame("Flowmodoro App");
        // frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        // make elements
        JLabel mainLabel = new JLabel("Load Saved Timers?", SwingConstants.CENTER);
        JButton yesButton = new JButton("Yes");
        JButton noButton = new JButton("No");

        frame.setLayout(new BorderLayout());

        changeLogo("flow");

        buttonPanel = new JPanel();
        buttonPanel.add(yesButton);
        buttonPanel.add(noButton);

        frame.add(logoLabel, BorderLayout.NORTH);
        frame.add(mainLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        yesButton.addActionListener(e -> {
            loadTimerLog();
            frame.dispose();
            runApp();
        });

        noButton.addActionListener(e -> {
            frame.dispose();
            runApp();
        });

        // frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: main timer homescreen that allows you to start the timer ("X") or
    // view the timers ("Y")
    private void runApp() {
        frame = new JFrame("Flowmodoro App");
        // frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                saveApp();
            }
        });
        frame.setSize(300, 200);

        // make elements
        timerLabel = new JLabel("0:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("console", Font.BOLD, 40));
        startButton = new JButton("Start");
        viewButton = new JButton("View History");

        frame.setLayout(new BorderLayout());

        changeLogo("flow");

        buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(viewButton);

        frame.add(logoLabel, BorderLayout.NORTH);
        frame.add(timerLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        startButton.addActionListener(e -> startWorkTimer());
        viewButton.addActionListener(e -> showHistoryScreen());

        // frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: initializes json related objects and timer related objects as well
    // as the visual element
    private void init() throws FileNotFoundException {
        timer = new Timer();
        log = new TimerLog();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        ImageIcon logoIcon = new ImageIcon("./data/flow.png");
        logoLabel = new JLabel(logoIcon, SwingConstants.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: starts the workTimer and lets user stop the timer or discard it and
    // exit to home screen
    private void startWorkTimer() {
        timer.startWork();
        removeAllActionListeners(startButton);

        changeLogo("work");

        startTime = System.currentTimeMillis();
        startButton.setText("Stop Timer");

        startButton.addActionListener(e -> stopWorkTimer());
        //System.out.println("\tTimer has been started");

        // Create a Swing Timer that ticks every 1 second
        swingTimer = new javax.swing.Timer(1000, e -> {
            long elapsed = (System.currentTimeMillis() - startTime) / 1000;
            timerLabel.setText(timer.convert(elapsed));
        });

        swingTimer.start();
        //System.out.println("Timer has been started");
    }

    // REQUIRES: timer.startWork() must have been called
    // MODIFIES: this
    // EFFECTS: stops the workTimer, starts break timer, notifies user when break is
    // over lets user confirm when they are off break or discard the timer and exit
    // to the homescreen
    private void stopWorkTimer() {
        timer.stopWork();
        removeAllActionListeners(startButton);
        if (swingTimer != null) {
            swingTimer.stop();
        }

        changeLogo("break");

        startTime = System.currentTimeMillis();

        long breakTime = timer.getBreakLength();

        // Create a Swing Timer that ticks every 1 second
        swingTimer = new javax.swing.Timer(1000, e -> {
            timerLabel.setText(timer.convert(breakTime - ((System.currentTimeMillis() - startTime) / 1000)));
        });
        swingTimer.start();

        startButton.setText("End Break");
        startButton.addActionListener(e -> stopBreakTimer());
    }

    // REQUIRES: timer.stopWork() must have been called
    // MODIFIES: this
    // EFFECTS: stops the break Timer and lets user add it to a history log of
    // timers if they wish or exit to the homescreen
    private void stopBreakTimer() {
        if (swingTimer != null) {
            swingTimer.stop();
        }
        // String time = timer.stopBreak();
        removeAllActionListeners(startButton);

        changeLogo("flow");

        startButton.setText("Save Timer");
        startButton.addActionListener(e -> {
            log.add(timer);
            startButton.setText("Saved");
            frame.dispose();
            runApp();
        });

        //System.out.println("\tCongratuations you have completed a Flowmodoro Cycle");
        //System.out.println("\tYou were on break for " + time);
        //System.out.println("\tWould you like to add this timer to the history log?");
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

    // MODIFIES: this
    // EFFECTS: resets the action listner for the button, basically enables button
    // reuse
    public static void removeAllActionListeners(AbstractButton button) {
        for (ActionListener al : button.getActionListeners()) {
            button.removeActionListener(al);
        }
    }

    // MODFIES: this
    // EFFECTS: shows the list of Timers ("X") in our TimerLog ("Y") as a
    // SwingWindow
    private void showHistoryScreen() {
        frame.dispose(); // close current window

        frame = new JFrame("Timer History");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                runApp();
            }
        });
        frame.setSize(400, 500);
        frame.setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(makeTimerLogPanel());

        // Add to frame
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(makeStatsButton(), BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECT: Changes the image at the top of the UI for User to see the current
    // state of the timer
    private void changeLogo(String name) {
        ImageIcon logoIcon = new ImageIcon("./data/flow.png");

        if (name.equalsIgnoreCase("work")) {
            logoIcon = new ImageIcon("./data/work.png");
        } else if (name.equalsIgnoreCase("break")) {
            logoIcon = new ImageIcon("./data/break.png");
        }
        Image scaled = logoIcon.getImage().getScaledInstance(200, -1, java.awt.Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(scaled);
        logoLabel.setIcon(logoIcon);
        frame.repaint();
    }

    // MODIFIES: this
    // EFFECTS: Helper method for showing list of timers, goes through all timers in
    // timerlog
    // and presents them as checkboxes for removal
    private JPanel makeTimerLogPanel() {
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        // We keep checkboxes to track selected timers
        checkBoxes = new ArrayList<>();

        for (Timer t : log.getLog()) {

            String text = "Work: " + t.convert(t.getWorkLength()) + "   Break: " + t.convert(t.getBreakLength());

            JCheckBox cb = new JCheckBox(text);
            checkBoxes.add(cb);

            JPanel row = new JPanel(new BorderLayout());
            row.add(cb, BorderLayout.WEST);

            listPanel.add(row);
        }

        return listPanel;
    }

    // MODIFIES: this
    // EFFECTS: helper for showing list of Timers.
    // Handles the logic for the two user stories related to modifying the Xs added
    // to the Y
    private JPanel makeStatsButton() {
        JTextArea statsArea = new JTextArea(6, 20);
        statsArea.setEditable(false);
        statsArea.setOpaque(false);

        JButton statsButton = new JButton("Calc Stats");
        statsButton.addActionListener(e -> {
            log.calculateStats();
            Timer tmp = new Timer();
            statsArea.setText("Total Work Time: " + tmp.convert(log.getTotalWork()) + "\n"
                    + "Total Break Time: " + tmp.convert(log.getTotalBreak()) + "\n"
                    + "Avg Work: " + log.getAvgWork() + "\n"
                    + "Avg Break: " + log.getAvgBreak());
        });

        // bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(makeRemoveButton());
        bottomPanel.add(statsButton);
        bottomPanel.add(statsArea);

        return bottomPanel;
    }

    // MODIFIES: this
    // EFFECTS: Creates the remove button and handles the remove button logic for
    // removing Xs from the Y
    private JButton makeRemoveButton() {
        JButton removeButton = new JButton("Remove");
        removeButton.addActionListener(e -> {
            // remove selected timers from log
            ArrayList<Integer> toRemove = new ArrayList<>();

            for (int i = 0; i < checkBoxes.size(); i++) {
                if (checkBoxes.get(i).isSelected()) {
                    toRemove.add(i);
                }
            }

            for (int i : toRemove) {
                log.remove(log.getLog().remove(i));
            }

            frame.dispose();
            showHistoryScreen(); // refresh the screen
        });
        return removeButton;
    }
}
