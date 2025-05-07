import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

public class FSMDesigner {

    private static FSM fsm = new FSM();


    public static void main(String[] args) {
        if (args.length == 0) {
            String versionNo = "v1.0"; 
            String currentDate = LocalDateTime.now().toString();
            System.out.println("FSM DESIGNER " + versionNo + " " + currentDate);

            System.out.print("? ");
        } else {
            handleFileCommands(args[0]);
        }
    }

    public static void processCommand(String command) {

        if (command.contains(";")) {
            command = command.split(";")[0].trim();
        }
        if (!command.isEmpty()) {
            executeCommand(command);
        }
    }

    public static void executeCommand(String command) {
        if (command.equalsIgnoreCase("EXIT;")) {
            System.out.println("TERMINATED BY USER");
            System.exit(0);
        } else if (command.startsWith("LOGGING ")) {
            handleLogCommand(command);
        } else if (command.startsWith("SYMBOLS ")) {
            handleSymbolsCommand(command);
        } else if (command.startsWith("STATES ")) {
            handleStatesCommand(command);
        } else if (command.startsWith("INITIAL-STATE ")) {
            handleInitialStateCommand(command);
        } else if (command.startsWith("FINAL-STATES ")) {
            handleFinalStatesCommand(command);
        } else if (command.startsWith("TRANSITIONS ")) {
            handleTransitionsCommand(command);
        } else if (command.startsWith("PRINT-FSM")) {
            printFSM();
        } else if (command.startsWith("COMPILE-FSM ")) {
            compileFSM(command.split(" ")[1]);
        } else if (command.startsWith("LOAD-FSM ")) {
            loadFSM(command.split(" ")[1]);
        } else if (command.startsWith("CLEAR-FSM")) {
            clearFSM();
        } else if (command.startsWith("EXECUTE-FSM ")) {
            executeFSM(command.split(" ")[1]);
        }
    }

    private static BufferedWriter logWriter = null;

    public static void handleLogCommand(String command) {
        String[] parts = command.split(" ");
        if (parts.length == 2) {
            String filename = parts[1].trim();
            try {
                if (logWriter != null) {
                    logWriter.close();
                    System.out.println("STOPPED LOGGING");
                }
                logWriter = new BufferedWriter(new FileWriter(filename));
                System.out.println("Logging to " + filename);
            } catch (IOException e) {
                System.out.println("Error opening log file: " + e.getMessage());
            }
        } else {
            if (logWriter == null) {
                System.out.println("LOGGING was not enabled");
            } else {
                System.out.println("STOPPED LOGGING");
                try {
                    logWriter.close();
                } catch (IOException e) {
                    System.out.println("Error stopping log file: " + e.getMessage());
                }
                logWriter = null;
            }
        }
    }

    public static void handleSymbolsCommand(String command) {
        String[] symbolsList = command.split(" ");
        for (String symbol : symbolsList) {
            if (!symbol.matches("[a-zA-Z0-9]+")) {
                System.out.println("Invalid symbol: " + symbol);
                continue;
            }
            if (fsm.getSymbols().contains(symbol)) {
                System.out.println("Warning: Symbol " + symbol + " already exists.");
            } else {
                fsm.addSymbol(symbol);
                System.out.println("Symbol " + symbol + " added.");
            }
        }
    }

    public static void handleStatesCommand(String command) {
        String[] statesList = command.split(" ");
        for (String state : statesList) {
            if (!state.matches("[a-zA-Z0-9]+")) {
                System.out.println("Invalid state: " + state);
                continue;
            }
            if (fsm.getStates().contains(state)) {
                System.out.println("Warning: State " + state + " already exists.");
            } else {
                fsm.addState(state);
                System.out.println("State " + state + " added.");
            }
        }
    }

    public static void handleInitialStateCommand(String command) {
        String[] parts = command.trim().split("\\s+");
        if (parts.length < 2) {
            System.out.println("Error: No initial state provided.");
            return;
        }

        String state = parts[1].trim();
        if (!fsm.getStates().contains(state)) {
            System.out.println("Warning: '" + state + "' is not in the list of declared states.");
        } else {
            fsm.setInitialState(state);
            System.out.println("Initial state has been set to: " + state);
        }
    }


    public static void handleFinalStatesCommand(String command) {
        String[] finalStatesList = command.split(" ");
        for (String state : finalStatesList) {
            if (!fsm.getStates().contains(state)) {
                System.out.println("Warning: State " + state + " is not declared.");
                continue;
            }
            fsm.addFinalState(state);
            System.out.println("Final state " + state + " added.");
        }
    }

    public static void handleTransitionsCommand(String command) {
        // "TRANSITIONS" kelimesini ayıklama
        String cleanedCommand = command.replace("TRANSITIONS", "").trim();
        if (cleanedCommand.isEmpty()) {
            System.out.println("No transitions provided.");
            return;
        }
        // Virgülle ayrılmış geçişler
        String[] transitionParts = cleanedCommand.split(",");
        for (String rawTransition : transitionParts) {
            String[] components = rawTransition.trim().split("\\s+");

            if (components.length != 3) {
                System.out.println("Invalid format. Expected: SYMBOL CURRENT_STATE NEXT_STATE");
                continue;
            }

            String symbol = components[0];
            String current = components[1];
            String next = components[2];
            if (!fsm.getSymbols().contains(symbol)) {
                System.out.println("Transition skipped. Undefined symbol: " + symbol);
                continue;
            }

            if (!fsm.getStates().contains(current) || !fsm.getStates().contains(next)) {
                System.out.println("Transition skipped. Undefined state(s): " + current + " or " + next);
                continue;
            }

            fsm.getTransitions().removeIf(t ->
                    t.getSymbol().equalsIgnoreCase(symbol) &&
                            t.getCurrentState().equalsIgnoreCase(current)
            );

            // Yeni geçişi oluşturup sonra ekle
            Transition t = new Transition(symbol, current, next);
            fsm.addTransition(t);

            // bilgi
            System.out.println("Added/Updated transition: " + current + " --" + symbol + "--> " + next);
        }
    }

    public static void printFSM() {
        System.out.println("FSM:");
        System.out.println(fsm.toString());
    }

    public static void compileFSM(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            System.out.println("Error: Filename cannot be empty.");
            return;
        }
        fsm.compileFSM(filename);
    }


    public static void clearFSM() {
        fsm.clear();
        System.out.println("FSM has been successfully reset.");
    }


    public static void loadFSM(String filename) {
        fsm = FSM.loadFSM(filename);
    }
    public static void executeFSM(String input) {
        StateSequenceRunner runner = new StateSequenceRunner(fsm);
        List<String> sequence = runner.stateSequenceRun(input);

        System.out.println("State Sequence: " + sequence);
        System.out.println("Final State: " + runner.getFinalState());
        System.out.println("Accepted: " + (runner.isAccepted() ? "YES" : "NO"));
    }
    public static void handleFileCommands(String filename) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = reader.readLine()) != null) {
                processCommand(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    } public static void showHelp() {
        System.out.println("Available Commands:");
        System.out.println("  SYMBOLS a b c            → Define symbols");
        System.out.println("  STATES Q0 Q1 Q2          → Define states");
        System.out.println("  INITIAL-STATE Q0         → Set initial state");
        System.out.println("  FINAL-STATES Q1 Q2       → Set final (accepting) states");
        System.out.println("  TRANSITIONS a Q0 Q1      → Add transitions (symbol fromState toState)");
        System.out.println("  PRINT-FSM                → Print the current FSM");
        System.out.println("  EXECUTE-FSM abbc         → Run an input on the FSM");
        System.out.println("  COMPILE-FSM filename.fs  → Save FSM to a file");
        System.out.println("  LOAD-FSM filename.fs     → Load FSM from file");
        System.out.println("  CLEAR-FSM                → Clear current FSM data");
        System.out.println("  LOGGING filename.txt     → Start or stop logging to file");
        System.out.println("  EXIT                     → Exit the program");
        System.out.println("  HELP                     → Show this help message");
    }
}
