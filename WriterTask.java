package studentscorelogger;


import java.io.IOException;
import java.util.List;

public class WriterTask implements Runnable {
    final ScoreLogger logger;
   final List<StudentScore> scores;

    public WriterTask(ScoreLogger logger, List<StudentScore> scores) {
        this.logger = logger;
        this.scores = scores;
    }

    @Override
    public void run() {
        for (StudentScore s : scores) {
            try {
                logger.logScore(s);
                Thread.sleep(5); 
            } catch (IOException | InterruptedException e) {
          
                Thread.currentThread().interrupt();
            }
        }
    }
}

