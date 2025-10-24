package studentscorelogger;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        String file = "scores.csv";
        Files.deleteIfExists(Path.of(file)); // clean start

        try (ScoreLogger logger = new ScoreLogger(file)) {
            List<StudentScore> batch1 = Arrays.asList(
                    new StudentScore("Alice", "R001", 85),
                    new StudentScore("Bob", "R002", 78),
                    new StudentScore("Charlie", "R003", 92)
            );

            List<StudentScore> batch2 = Arrays.asList(
                    new StudentScore("Diana", "R004", 88),
                    new StudentScore("Ethan", "R005", 73),
                    new StudentScore("Fiona", "R006", 95)
            );

            Thread t1 = new Thread(new WriterTask(logger, batch1), "Writer-1");
            Thread t2 = new Thread(new WriterTask(logger, batch2), "Writer-2");

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println("All threads finished. Scores written to " + file);
            Files.lines(Path.of(file)).forEach(System.out::println);
        }
    }
}
