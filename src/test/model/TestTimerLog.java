package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTimerLog {
    TimerLog testLog;

    @BeforeEach
    void runBefore() {
        testLog = new TimerLog();
    }

    @Test
    void constructorTest() {
    }
}
