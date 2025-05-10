import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class CommandParser {
    private final FSM fsm;
    private final Scanner scanner;
    private PrintWriter logWriter;
    private boolean loggingEnabled;
    private final String version;

    public CommandParser(String version) {
        this.fsm = new FSM();
        this.scanner = new Scanner(System.in);
        this.loggingEnabled = false;
        this.version = version;
    }

    public void start(String[] args) {
        printWelcome();
        //if command line arguments provided process it
        if (args.length > 0) {
            try {
                processFile(args[0]);
            } catch (Exception e) {
                logError("Error reading file: " + e.getMessage());
            }
            return;
        }

        while (true) { //improved the loop
            try {
                System.out.print("? ");
                String input = readMultiLineCommand();
                if (input == null || input.isEmpty()) continue;

                String[] parts = parseCommand(input);
                if (parts == null) continue;

                executeCommand(parts[0], parts[1]);
            } catch (Exception e) {
                logError("Error: " + e.getMessage());
            }
        }
    }

    private String readMultiLineCommand() {
        StringBuilder command = new StringBuilder();
        String line;

        do {
            line = scanner.nextLine();
            logInput(line);
            // Skip empty lines and full comment lines
            if (line.trim().isEmpty() || line.trim().startsWith(";")) {
                continue;
            }
            command.append(line);
            if (line.contains(";")) break;
            command.append(" "); // Use space instead of newline
        } while (scanner.hasNextLine());
        return command.toString().trim();
    }
    private String[] parseCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }
        String[] parts = input.split(";", 2);
        String commandLine = parts[0].trim().replaceAll("\\s+", " ");
        if (commandLine.isEmpty()) return null;

        String[] tokens = commandLine.split(" ", 2);
        String command = tokens[0].toUpperCase(Locale.ENGLISH); //küçük i harfini I yerine İ ye dönüştürdüğünden dolayı Locale.ENGLISH eklendi
        String args = tokens.length > 1 ? tokens[1].trim() : "";
        return new String[]{command, args};
    }
    private void executeCommand(String command, String args) throws Exception {
        switch (command) {
            case "EXIT": handleExit(); break;
            case "LOG": handleLog(args); break;
            case "SYMBOLS": handleSymbols(args); break;
            case "STATES": handleStates(args); break;
            case "INITIAL-STATE": handleInitialState(args); break; //fixed wrong case name
            case "FINAL-STATES": handleFinalStates(args); break;
            case "TRANSITIONS": handleTransitions(args); break;
            case "PRINT": handlePrint(args); break;
            case "COMPILE": handleCompile(args); break;
            case "LOAD": handleLoad(args); break;
            case "EXECUTE": handleExecute(args); break;
            case "CLEAR": handleClear(); break;
            default: logError("Unknown command: " + command);
        }
    }
    private void printWelcome() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM d, yyyy, HH:mm");
        System.out.println("FSM DESIGNER " + version + " " + dateFormat.format(new Date()));
    }
    private void handleExit() {
        logOutput("TERMINATED BY USER");
        if (loggingEnabled && logWriter != null) {
            logWriter.close();
        }
        System.exit(0);
    }
    private void handleLog(String filename) throws IOException {
        if (filename.isEmpty()) {
            if (loggingEnabled) {
                logWriter.close();
                loggingEnabled = false;
                logOutput("STOPPED LOGGING");
            } else {
                logOutput("LOGGING was not enabled");
            }
            return;
        }
        if (loggingEnabled && logWriter!=null) {
            logWriter.close();
        }
        try { //improved logging by using try catch
            logWriter = new PrintWriter(new FileWriter(filename));
            loggingEnabled = true;
            logOutput("Logging to " + filename);
        } catch (IOException e) {
            logError("Could not create log file: " + e.getMessage());
        }
    }
    private void handleSymbols(String args) {
        if (args.isEmpty()) {
            logOutput("SYMBOLS: " + String.join(", ", fsm.getSymbols()));
            return;
        }
        for (String symbol : args.split("\\s+")) {
            try {
                if (fsm.getSymbols().contains(symbol)) {
                    logWarning( symbol + " was already declared as a symbol.");
                    continue;
                }
                fsm.addSymbol(symbol);
            } catch (IllegalArgumentException e) {
                logWarning(e.getMessage());
            }
        }
    }
    int firstStateToInitial =0; // to make the first state in handleStates arguments initial state for only one time per run
    private void handleStates(String args) {
        if (args.isEmpty()) {
            StringBuilder sb = new StringBuilder("STATES: ");
            for (String state : fsm.getStates()) {
                sb.append(state);
                sb.append(", ");
            }
            if (sb.length() > 8) sb.setLength(sb.length() - 2); //changed sb.length()>7 to 8
            logOutput(sb.toString());
            return;
        }
        for (String state : args.split("\\s+")) {
            state=state.trim();
            try {
                fsm.addState(state);
                if (firstStateToInitial ==0){
                    fsm.setInitialState(state);
                    firstStateToInitial++;
                }
            } catch (IllegalArgumentException e) {
                logWarning(e.getMessage());
            }
        }
    }
    private void handleInitialState(String arg) {
        if (arg.isEmpty()) {
            if (fsm.getInitialState()==null) {
                logWarning("An initial state has not been declared");
                return;
            }
            logOutput("INITIAL STATE: " + fsm.getInitialState());
            return;
        }
        String[] parts = arg.split("\\s+");
        String state = parts[0].toUpperCase();
        if (parts.length > 1) {
            logWarning("Cannot set initial state to more than one symbol");
            return;
        }
        if (!state.matches("[a-zA-Z0-9]+")) {
            logWarning("Invalid state name: " + state);
            return;
        }

        try {
            if (!fsm.containsState(state)) {
                fsm.addState(state);
                logWarning(state + " was not previously declared as a state");
            }
            fsm.setInitialState(state);
            firstStateToInitial++;
        } catch (IllegalArgumentException e) {
            logError(e.getMessage());
        }
    }
    private void handleFinalStates(String args) {
        if (args.isEmpty()) {
            logOutput("FINAL STATES: " + String.join(", ", fsm.getFinalStates()));
            return;
        }

        for (String state : args.split("\\s+")) {
            if (!state.matches("[a-zA-Z0-9]+")) { //uygun formatta mı diye bakıyoruz
                logWarning("Invalid state name: " + state);
                continue;
            }
            if (fsm.isFinalState(state)) { // daha önce zaten final state listesinde var mı diye bakıyoruz
                logWarning(state + " was already declared as a final state");
                continue;
            }
            try {
                if (!fsm.containsState(state)) { //eğer state olarak daha önce eklenmediyse finalState olarak eklemeden önce listeye ekliyoruz
                    fsm.addState(state);
                    logWarning(state + " was not previously declared as a state");
                }
                fsm.addFinalState(state);
            } catch (IllegalArgumentException e) {
                logWarning(e.getMessage());
            }
        }
    }
    private void handleTransitions(String args) {
        if (args.isEmpty()) {
            logError("No transitions provided");
            return;
        }

        for (String transition : args.split(",")) {
            String[] parts = transition.trim().split("\\s+");
            if (parts.length != 3) {
                logError("Invalid transition: " + transition.trim());
                continue;

            }
            String symbol = parts[0].toUpperCase();
            String currentState = parts[1].toUpperCase();
            String nextState = parts[2].toUpperCase();

            // Check if fsm contains the symbol
            if (!fsm.containsSymbol(symbol)) {
                logError("Invalid symbol: " + symbol);
                continue;
            }
            // Check if fsm contains currentState
            if (!fsm.containsState(currentState)) {
                logError("Invalid current state: " + currentState);
                continue;
            }
            //check if fsm contains nextState
            if (!fsm.containsState(nextState)) {
                logError("Invalid next state: " + nextState);
                continue;
            }
            // Check if a transition with same symbol,currentState exist and if it does replace it with the new one
            boolean overriding = false;
            for (Transition t : fsm.getTransitions()) {
                if (t.matches(symbol, currentState)) {
                    fsm.getTransitions().remove(t);
                    overriding = true;
                    break;
                }
            }
            try {
                if (overriding) {
                    logWarning("Overriding existing transition for <" + symbol + "," + currentState + ">");
                }
                fsm.addTransition(new Transition(parts[0], parts[1], parts[2]));
            } catch (IllegalArgumentException e) {
                logError(e.getMessage());
            }
        }
    }
    private void handlePrint(String filename) throws IOException {
        if (filename.isEmpty()) { //return fsm.toString method if no filename is given
            logOutput(fsm.toString());
            return;
        }
        if (filename.trim().split(" ").length>1){ //check if filename contains spaces and longer than one word
            logError("Invalid filename: Filename should not contain spaces: "+filename);
            return;
        }
        try (PrintWriter writer = new PrintWriter(filename)) {
            // check if the symbol/state is empty
            if (!fsm.getSymbols().isEmpty()) {
                writer.println("SYMBOLS " + String.join(" ", fsm.getSymbols()) + ";");
            }
            if (!fsm.getStates().isEmpty()) {
                writer.println("STATES " + String.join(" ", fsm.getStates()) + ";");
            }
            if  (fsm.getInitialState()!=null){
                writer.println("INITIAL-STATE " + fsm.getInitialState() + ";");
            }
            if (!fsm.getFinalStates().isEmpty()){
                writer.println("FINAL-STATES " + String.join(" ", fsm.getFinalStates()) + ";");
            }
           //updated version
            if (!fsm.getTransitions().isEmpty()){
                StringBuilder sb = new StringBuilder("TRANSITIONS ");
                for (Transition t : fsm.getTransitions()) {
                    sb.append(t.getSymbol()).append(" ").append(t.getCurrentState()).append(" ").append(t.getNextState()).append(", ");
                    sb.setLength(sb.length() - 2);
                    sb.append(";");
                    writer.println(sb);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Problem occurred while writing FSM contents in to " + filename + " path");
        }
        logOutput("Saved to " + filename);
    }

    private void handleCompile(String filename) {
        if (filename == null || filename.isEmpty()) {
            logError("No filename provided");
            return;
        }
        if (filename.trim().split(" ").length>1) {
            logError("Filename should not contain spaces");
            return;
        }
        try {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
                oos.writeObject(fsm);
                logOutput("Compiled successfully to " + filename);
            }
        } catch (IOException e) {
            logError("Error compiling FSM: " + e.getMessage());
        }
    }

    private void handleLoad(String filename) throws Exception {
        //check if its empty
        if (filename == null || filename.isEmpty()) {
            logError("No filename provided");
            return;
        }
        //check if filename contain whitespaces
        if (filename.trim().split(" ").length>1) {
            logError("Filename should not contain spaces");
            return;
        }
        //check if its binary file
        if (filename.endsWith(".fs")) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
                FSM loaded = (FSM) ois.readObject();
                this.fsm.copyFrom(loaded);
                logOutput("Loaded FSM from binary file successfully");
            } catch (IOException e) {
                logError("Error occurred while loading FSM: " + filename);
            }
        } else { // if it does not end with .fs try to execute commands from file
            try {
                processFile(filename);
                logOutput("Loaded FSM from other file successfully");
            } catch (Exception e) {
                logError("Error occurred while processing file :" + filename);
                e.printStackTrace(); //geçici
            }
        }
    }

    private void processFile(String filename) throws Exception {
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            StringBuilder commandBuilder = new StringBuilder();
            int lineNumber = 0;

            while (fileScanner.hasNextLine()) {
                lineNumber++;
                String line = fileScanner.nextLine();

                // Skip empty and comment lines
                if (line.trim().isEmpty() || line.trim().startsWith(";")) {
                    continue;
                }

                commandBuilder.append(line);

                // If this line contains a semicolon, process the command
                if (line.contains(";")) {
                    String fullCommand = commandBuilder.toString();
                    try {
                        String[] parts = parseCommand(fullCommand);
                        if (parts != null) {
                            executeCommand(parts[0], parts[1]);
                        }
                    } catch (Exception e) {
                        logError("Error on line " + lineNumber + ": " + e.getMessage());
                    }
                    //reset
                    commandBuilder = new StringBuilder();
                } else {
                    // Add space for next line
                    commandBuilder.append(" ");
                }
            }
            // log warning if there is unfinished command
            if (!commandBuilder.isEmpty()) {
                logWarning("File ended with unfinished command (no semicolon)");
            }
        }
    }
    private void handleExecute(String input) {
        if (input.isEmpty()) {
            logError("No input provided");
            return;
        }
        // Create a StateSequenceRunner object
        StateSequenceRunner runner = new StateSequenceRunner(fsm);
        try {
            // Run the input through the FSM
            runner.stateSequenceRun(input);
            // Get and log the result
            logOutput(runner.getResult());
        } catch (IllegalStateException e) {
            logError("FSM Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            logError("Input Error: " + e.getMessage());
        }
    }
    private void handleClear() {
        fsm.clear();
        logOutput("FSM cleared");
    }
    private void logInput(String input) {
        if (loggingEnabled) {
            logWriter.println("> " + input);
            logWriter.flush();
        }
    }
    private void logOutput(String output) {
        System.out.println(output);
        if (loggingEnabled) {
            logWriter.println(output);
            logWriter.flush();
        }
    }
    private void logWarning(String message) {
        String warning = "WARNING: " + message;
        System.out.println(warning);
        if (loggingEnabled) {
            logWriter.println(warning);
            logWriter.flush();
        }
    }
    private void logError(String message) {
        String error = "ERROR: " + message;
        System.out.println(error);
        if (loggingEnabled) {
            logWriter.println(error);
            logWriter.flush();
        }
    }
}