package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTimer {
    private Timer testTimer;
    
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

    @Test
    void convertTests() {
        assertEquals("Error: Invalid time", testTimer.convert(-5));
        assertEquals("0 second ", testTimer.convert(0));
        assertEquals("5 seconds ", testTimer.convert(5));
        assertEquals("1 second ", testTimer.convert(1));
        assertEquals("2 minutes ", testTimer.convert(120));
        assertEquals("1 minute 5 seconds ", testTimer.convert(65));
        assertEquals("1 hour ", testTimer.convert(3600));
        assertEquals("1 hour 30 minutes ", testTimer.convert(5400));
        assertEquals("1 hour 1 minute 5 seconds ", testTimer.convert(3665));
        assertEquals("2 hours ", testTimer.convert(7200));
        assertEquals("2 minutes ", testTimer.convert(120));
        assertEquals("2 seconds ", testTimer.convert(2));
        assertEquals("2 hours 3 minutes 4 seconds ", testTimer.convert(7384));
    }

    //TODO: Ask TA: Do we need to test this? since its just method calls to a class that
    //we didn't write?
    @Test
    void toJsonTest() {

    }
}
