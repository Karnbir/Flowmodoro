package persistence;

import model.Timer;
import model.TimerLog;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkTimer(long workLength, long breakLength, boolean completed, Timer timer) {
        assertEquals(workLength, timer.getWorkLength());
        assertEquals(breakLength, timer.getBreakLength());
        assertEquals(completed, timer.getCompleted());
    }
}
