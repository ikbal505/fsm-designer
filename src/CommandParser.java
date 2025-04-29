import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommandParser {
    private FSM fsm;
    private Logger logger;
    private FSMSerializer serializer;

    public CommandParser(FSM fsm, Logger logger, FSMSerializer serializer) {
        this.fsm = fsm;
        this.logger = logger;
        this.serializer = serializer;
    }

    public String parse(String input) {
        String commandLine = input.split(";")[0].trim();
        if (commandLine.isEmpty()) {
            return "";
        }

        List<String> tokens = tokenize(commandLine);
        if (tokens.isEmpty()) {
            return "Error: Empty command";
        }

        String command = tokens.get(0).toUpperCase();
        String[] args = tokens.size() > 1 ? tokens.subList(1, tokens.size()).toArray(new String[0]) : new String[0];

    }
}