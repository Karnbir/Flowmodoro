package persistence;

import model.Timer;
import model.TimerLog;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Credit: This class is a modified version of JsonWriterTest from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyTimerLog() {
        try {
            TimerLog tl = new TimerLog();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyTimerLog.json");
            writer.open();
            writer.write(tl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyTimerLog.json");
            tl = reader.read();
            assertEquals(0, tl.getTotalWork());
            assertEquals(0, tl.getTotalBreak());
            assertEquals(0, tl.getAvgWork());
            assertEquals(0, tl.getAvgBreak());
            assertTrue(tl.getLog().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralTimerLog() {
        try {
            TimerLog tl = new TimerLog();
            tl.add(new Timer(120,40));
            tl.add(new Timer(80,27));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralTimerLog.json");
            writer.open();
            writer.write(tl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralTimerLog.json");
            tl = reader.read();
            assertEquals(200, tl.getTotalWork());
            assertEquals(67, tl.getTotalBreak());
            assertEquals(100.00, tl.getAvgWork());
            assertEquals(33.50, tl.getAvgBreak());
            List<Timer> timers = tl.getLog();
            assertEquals(2, timers.size());
            checkTimer(120,40,true,timers.get(0));
            checkTimer(80,27,true,timers.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}