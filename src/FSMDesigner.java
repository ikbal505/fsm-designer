public class FSMDesigner {
    private static final String VERSION = "1.0";

    public static void main(String[] args) {
        // Creating the command parser with the FSM version
        CommandParser parser = new CommandParser(VERSION);

        // Starting the parser
        parser.start(args);
    }
}