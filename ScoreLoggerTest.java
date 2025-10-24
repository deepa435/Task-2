package studentscorelogger;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreLoggerTest {
    private Path tempFile;

    @AfterEach
    void cleanup() throws IOException {
        if (tempFile != null && Files.exists(tempFile)) {
            Files.delete(tempFile);
        }
    }

    @Test
    void testSingleThreadWrite() throws Exception {
        tempFile = Files.createTempFile("scores-single", ".csv");
        try (ScoreLogger logger = new ScoreLogger(tempFile.toString())) {
            logger.logScore(new StudentScore("Test", "T001", 100));
        }
        List<String> lines = Files.readAllLines(tempFile);
        assertEquals(1, lines.size());
        assertTrue(lines.get(0).contains("T001"));
    }

    @Test
    void testMultiThreadedWrites() throws Exception {
        tempFile = Files.createTempFile("scores-multi", ".csv");
        try (ScoreLogger logger = new ScoreLogger(tempFile.toString())) {
            int threads = 2;
            int perThread = 5;
            List<Thread> threadList = new ArrayList<>();
            for (int i = 0; i < threads; i++) {
                List<StudentScore> batch = new ArrayList<>();
                for (int j = 0; j < perThread; j++) {
                    batch.add(new StudentScore("S" + i + "-" + j, "R" + i + "-" + j, 50 + j));
                }
                Thread t = new Thread(new WriterTask(logger, batch));
                threadList.add(t);
                t.start();
            }
            for (Thread t : threadList) t.join();
        }
        List<String> lines = Files.readAllLines(tempFile);
        assertEquals(2 * 5, lines.size());
    }
}
