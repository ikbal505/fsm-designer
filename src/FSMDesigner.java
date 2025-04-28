import java.util.Scanner;
public class FSMDesigner {
        public static void main(String[] args) {
            System.out.println("FSM DESIGNER 1.0 " + java.time.LocalDateTime.now());
            Scanner sc = new Scanner(System.in);
            System.out.print("? ");
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.startsWith(";") || line.isEmpty()) {
                    System.out.print("? ");
                    continue;
                }
                if (!line.endsWith(";")) {
                    System.out.println("Command must end with ';'");
                } else {
                    String cmd = line.substring(0, line.length()-1).trim();
                    if ("EXIT".equalsIgnoreCase(cmd)) {
                        System.out.println("TERMINATED BY USER");
                        break;
                    }
                    // The operations to be performed when commands are processed will be added.
                    System.out.println("Command received: " + cmd);
                }
                System.out.print("? ");
            }
            sc.close();
        }
    }

