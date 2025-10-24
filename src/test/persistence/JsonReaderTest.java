package persistence;

import model.Timer;
import model.TimerLog;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            TimerLog tr = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyTimerLog.json");
        try {
            TimerLog tr = reader.read();
            assertEquals(0, tr.getTotalWork());
            assertEquals(0, tr.getTotalBreak());
            assertEquals(0, tr.getAvgWork());
            assertEquals(0, tr.getAvgBreak());
            assertTrue(tr.getLog().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralTimerLog.json");
        try {
            TimerLog tr = reader.read();
            assertEquals(120, tr.getTotalWork());
            assertEquals(40, tr.getTotalBreak());
            assertEquals(60, tr.getAvgWork());
            assertEquals(60, tr.getAvgBreak());
            List<Timer> timers = tr.getLog();
            assertEquals(2, timers.size());
            checkTimer(60,60,20,true,"60 seconds",timers.get(0));
            checkTimer(60,60,0,false,"",timers.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}