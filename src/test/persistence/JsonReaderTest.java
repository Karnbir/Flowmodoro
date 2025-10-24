package persistence;

import model.Timer;
import model.TimerLog;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Credit: This class is a modified version of JsonReaderTest from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo


@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            TimerLog tl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyTimerLog.json");
        try {
            TimerLog tl = reader.read();
            assertEquals(0, tl.getTotalWork());
            assertEquals(0, tl.getTotalBreak());
            assertEquals(0, tl.getAvgWork());
            assertEquals(0, tl.getAvgBreak());
            assertTrue(tl.getLog().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralTimerLog.json");
        try {
            TimerLog tl = reader.read();
            assertEquals(130, tl.getTotalWork());
            assertEquals(80, tl.getTotalBreak());
            assertEquals(65.00, tl.getAvgWork());
            assertEquals(40.00, tl.getAvgBreak());
            List<Timer> timers = tl.getLog();
            assertEquals(2, timers.size());
            checkTimer(60,20,true,timers.get(0));
            checkTimer(70,60,true,timers.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}