package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTimer {
    Thread testThread;
    Timer testTimer;
    
    @BeforeEach
    void runBefore() {
        testTimer = new Timer();
        testThread = new Thread(testTimer);
    }

    @Test
    void constructorTest() {
        assertFalse(testTimer.getCompleted());
        assertEquals(0,testTimer.getSeconds());
        assertEquals(0,testTimer.getWorkLength());
        assertEquals(0,testTimer.getBreakLength());
    }

    @Test
    void startWorkTest() {
        try {
            testTimer.startWork();
            Thread.sleep(1001);
            assertEquals(1,testTimer.getSeconds());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void stopWorkTest() {
        try {
            testTimer.startWork();
            Thread.sleep(1001);
            testTimer.stopWork();
            assertEquals(0,testTimer.getSeconds());
            assertEquals(1,testTimer.getWorkLength());
            assertEquals(testTimer.getWorkLength()/3,testTimer.getBreakLength());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void stopBreakTest() {
        try {
            testTimer.startWork();
            Thread.sleep(3001);
            testTimer.stopWork();
            Thread.sleep(1001);
            testTimer.stopBreak();
            assertEquals(1,testTimer.getSeconds());
            assertEquals(3,testTimer.getWorkLength());
            assertEquals(testTimer.getWorkLength()/3,testTimer.getBreakLength());
            assertTrue(testTimer.getCompleted());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
