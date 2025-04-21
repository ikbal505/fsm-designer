import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {
    private PrintWriter writer;
    private boolean isLogging;

    public void startLogging(String filename) {
        try {
            if (isLogging) {
                stopLogging();}
            writer = new PrintWriter(new FileWriter(filename));
            isLogging = true;
            System.out.println("Logging started."); // ek bilgi
        } catch (IOException e) {
            System.out.println("Error: Could not start logging.");
        }
    }
    public void stopLogging() {
        if (isLogging) {
            writer.close();
            isLogging = false;
            System.out.println("Logging stopped.");
        } else {
            System.out.println("Logging was not active.");
        }
    }
    public void logCommand(String command) {
        if (isLogging) {
            writer.println("> " + command);
            writer.flush();
        }
    }
    public void logResponse(String response) {
        if (isLogging) {
            writer.println(response);
            writer.flush();}
    }
    public void logWarning(String warning) {
        if (isLogging) {
            writer.println("Warning: " + warning);
            writer.flush();}
    }
    public void logError(String error) {
        if (isLogging) {
            writer.println("Error: " + error);
            writer.flush();}
    }
    public boolean isLogging() {
        return isLogging;}
}