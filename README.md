# Flowmodoro 
## What is it?
A variant on the traditional pomodoro timer, but instead of relying on fixed work and rest intervals (eg. 25 min work / 5 min break, 50 min work / 10 work break, etc...) flowmodoro is a timer that counts up and allows you to continue working until you are out of [**flow**](https://en.wikipedia.org/wiki/Flow_(psychology)) and *actually* want a break. Then the app automatically, calculates a break time for you based on the length of your work session, starts counting down, and notifies you when its time to get back to work and re-enter flow.

## Who is this for?
Anyone who enjoys the productivity benefit from pomodoro timers but finds the fixed work/rest times interuptive or restrictive on their work sessions. Ideal for students, professionals, or anyone serious about their producitvity.

## Why I made it?
There are many pomodoro based productivity timers out there but nothing exists that exactly follows my views on flow and work/rest timing. Therefore I'm making this app for myself first and foremost with all the features and abilities I've always wanted to have in a *pomodoro* timer

## User Stories:
- As a user, I want to be able to start and stop a work timer that counts up
- As a user, I want to be able to stop an automatically started rest timer (based off of the work timer) that counts down
- As user, I want to be able to confirm if I want to add the timer to a history log once I've completed a work/rest cycle (useful for cases where timers were accidentally left on too long)
- As a user, I want to be able to view a list of previously completed timers as a history log
- As a user, I want to be able to remove a timer from the history log
- As a user, I want to be able to see statistics about my work and rest times based off the history log
- As a user, when I select the quit option from the application menu, I want to be reminded to save my timer history log to file and have the option to do so or not.
- As a user, when I start the application, I want to be given the option to load my timer history log from file.

# Instructions for End User
- You can view the panel that displays the Xs that have already been added to the Y by pressing the View History Button on the Timer Screen
- You can generate the first required action related to the user story "adding multiple Xs to a Y" by pressing Save Timer to add the "X" to the "Y" or Remove Button to remove an "X" from the "Y"
- You can generate the second required action related to the user story "adding multiple Xs to a Y" by pressing Calc Stats button on the View History Window 
- You can locate my visual component by looking at the graphic presented to at the top of the window (Says "Flowmodoro" and cycles between "Worktime" and "Breaktime")
- You can save the state of my application by closing the main timer window a popup will appear asking you if you want to save the timers to file with options yes and no
- You can reload the state of my application by opening up the application you are presented with an option to load the timers or no (by pressing yes and no) before proceeding to the main application window.

# Phase 4: Task 2
- Thu Nov 27 14:14:07 PST 2025
- Timer added to log
- Thu Nov 27 14:14:10 PST 2025
- Statistics were calculated

# Phase 4: Task 3
* If I had more time to work on this project, I would refactor the UI packages to reduce coupling. This could be done by splitting the UI interface into multiple classes and ensuring that `Timer` is accessed only through `TimerLog`. While refactoring to satisfy the 25-line method limit in checkstyle, I found myself breaking methods apart in ways that introduced many additional fields. This made the class harder to read and maintain. Following the example of `AlarmSystem`, which divides the UI into multiple subcomponents, a more modular structure would have improved cohesion and decreased coupling.

* I would also convert `TimerLog` into a singleton, since the application only ever needs one instance during its lifetime. Implementing the singleton pattern would help enforce this constraint and reduce the risk of bugs caused by unintended multiple instances.
