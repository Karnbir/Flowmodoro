package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTimerLog {
    TimerLog testLog;
    Timer t1;
    Timer t2;

    @BeforeEach
    void runBefore() throws Exception {
        testLog = new TimerLog();
        t1 = new Timer();
        t2 = new Timer();
    }

    @Test
    void constructorTest() {
        List<Timer> capturedLog = testLog.getLog();
        assertEquals(0,capturedLog.size());
        assertEquals(0,testLog.getTotalWork());
        assertEquals(0,testLog.getTotalBreak());
        assertEquals(0,testLog.getAvgWork());
        assertEquals(0,testLog.getAvgBreak());

    }

    @Test
    void addTest() {
        testLog.add(t1);
        List<Timer> capturedLog = testLog.getLog();
        assertEquals(1,capturedLog.size());
        assertEquals(t1, capturedLog.get(0));
        
        testLog.add(t2);
        capturedLog = testLog.getLog();
        assertEquals(2,capturedLog.size());
        assertEquals(t1, capturedLog.get(0));
        assertEquals(t2, capturedLog.get(1));
    }

    @Test
    void removeTest() {
        testLog.add(t1);
        testLog.add(t2);
        List<Timer> capturedLog = testLog.getLog();
        assertEquals(2,capturedLog.size());
        testLog.remove(t1);
        capturedLog = testLog.getLog();
        assertEquals(1,capturedLog.size());
        assertTrue(t2 == capturedLog.get(0));
        
        testLog.remove(t2);
        capturedLog = testLog.getLog();
        assertEquals(0,capturedLog.size());
    }

    @Test
    void statsTest() throws Exception {
        testLog.calculateStats();
        assertEquals(0,testLog.getLog().size());
        assertEquals(0,testLog.getTotalWork());
        assertEquals(0,testLog.getTotalBreak());
        assertEquals(0,testLog.getAvgWork());
        assertEquals(0,testLog.getAvgBreak());

        t1.startWork();
        t2.startWork();
        Thread.sleep(2000);
        t1.stopWork();
        Thread.sleep(1000);
        t2.stopWork();
        t1.stopBreak();
        Thread.sleep(1000);
        t2.stopBreak();

        testLog.add(t1);
        testLog.add(t2);
        
        testLog.calculateStats();
        assertEquals(2,testLog.getLog().size());
        assertEquals(5,testLog.getTotalWork());
        assertEquals(2,testLog.getTotalBreak());
        assertEquals(2.5,testLog.getAvgWork());
        assertEquals(1,testLog.getAvgBreak());

    }


}
