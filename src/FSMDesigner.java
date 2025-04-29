import java.time.LocalDateTime;
import java.util.Scanner;
public class FSMDesigner {
        public static void main(String[] args) {
            System.out.println("FSM DESIGNER 1.0 " + LocalDateTime.now());
            Scanner sc = new Scanner(System.in);
            System.out.print("? ");
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.startsWith(";") || line.isEmpty()) {
                    System.out.print("? ");
                    continue;
                }
                String cmd = null;
                if (!line.endsWith(";")) {
                    System.out.println("Command must end with ';'");
                } else {
                    cmd = line.substring(0, line.length() - 1).trim();
                    if ("EXIT".equalsIgnoreCase(cmd)) {
                        System.out.println("TERMINATED BY USER");
                        break;
                    }
                    String parsedLine = "";
                    System.out.println("Command received: " + parsedLine);

                    // Using parsedLine
                    String[] tokens = parsedLine.split("\\s+");
                    if (tokens.length > 0) {
                        String command = tokens[0].toUpperCase();

                        if (command.equals("SYMBOLS")) {
                            System.out.println("Preparing to add symbols...");
                        } else if (command.equals("STATES")) {
                            System.out.println("Preparing to add states...");
                        } else if (command.equals("INITIAL-STATE")) {
                            System.out.println("Preparing to set initial state...");
                        } else if (command.equals("FINAL-STATES")) {
                            System.out.println("Preparing to add final states...");
                        } else if (command.equals("TRANSITIONS")) {
                            System.out.println("Preparing to add transitions...");
                        } else {
                            System.out.println("Unknown command .");
                        }
                    }
                } // The operations to be performed when commands are processed will be added.
                System.out.println("Command received: " + cmd);
                System.out.print("? ");
            }

            sc.close();
        }
}

