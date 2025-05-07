public class FSMDesigner {
    private static final String VERSION = "1.0";

    public static void main(String[] args) {
        // Create the command parser with the FSM version
        CommandParser parser = new CommandParser(VERSION);

        // Start the parser, which will handle all the commands
        parser.start(args);
    }
}