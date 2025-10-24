package studentscorelogger;


	import java.io.BufferedWriter;
	import java.io.FileWriter;
	import java.io.IOException;

	public class ScoreLogger implements AutoCloseable {
	    
		BufferedWriter writer;

	    public ScoreLogger(String fileName) throws IOException {
	        writer = new BufferedWriter(new FileWriter(fileName, true)); 
	    }

	    public void logScore(StudentScore score) throws IOException {
	        synchronized (this) {
	            writer.write(score.toCsvLine());
	            writer.newLine();
	            writer.flush();
	        }
	    }

	    @Override
	    public void close() throws IOException {
	        
	           writer.close();
	        
	    }
}
