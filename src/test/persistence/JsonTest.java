package persistence;

import model.Timer;
import model.TimerLog;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkTimer(long duration, long workLength, long breakLength, boolean completed, String time, Timer timer) {
        assertEquals(duration, timer.getDuration());
        assertEquals(workLength, timer.getWorkLength());
        assertEquals(breakLength, timer.getBreakLength());
        assertEquals(completed, timer.getCompleted());
    }
}
