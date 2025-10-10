package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTimer {
    Timer testTimer;
    
    @BeforeEach
    void runBefore() {
        testTimer = new Timer();
    }

    @Test
    void constructorTest() {
        assertFalse(testTimer.getCompleted());
        assertEquals(0,testTimer.getWorkLength());
        assertEquals(0,testTimer.getBreakLength());
    }

    @Test
    void startWorkTest() { //nothing to test here since we will just log the current time

    }

    @Test
    void stopWorkTest() throws Exception {
        testTimer.startWork();
        Thread.sleep(1000);
        testTimer.stopWork();
        assertEquals(1,testTimer.getDuration());
        assertEquals(1,testTimer.getWorkLength());
        assertEquals(testTimer.getWorkLength()/3,testTimer.getBreakLength());
    }

    @Test
    void stopBreakTest() throws Exception {
        testTimer.startWork();
        Thread.sleep(3000);
        testTimer.stopWork();
        Thread.sleep(1000);
        testTimer.stopBreak();
        assertEquals(3,testTimer.getDuration());
        assertEquals(3,testTimer.getWorkLength());
        assertEquals(testTimer.getWorkLength()/3,testTimer.getBreakLength());
        assertTrue(testTimer.getCompleted());
    }
}
