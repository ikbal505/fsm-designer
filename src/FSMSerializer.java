import java.io.*;
public class FSMSerializer {
    // FSM must implement Serializable.
    public static void compileFSM(FSM fsm, String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("Error:Invalid filename");
            return;
        }

        try (FileOutputStream fileOut = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fileOut)){
            out.writeObject(fsm);
            System.out.println("Successfully compiled FSM");
        } catch (IOException e) {
            System.out.println("Error while compile FSM"+e.getMessage());
        }
    }
    public static FSM loadFSM(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("Error:Invalid filename");
            return null;
        }
        try (FileInputStream fileIn = new FileInputStream(fileName);
            ObjectInputStream in = new ObjectInputStream(fileIn)){
            FSM fsm = (FSM) in.readObject();
            System.out.println("Successfully loaded FSM");
            return fsm;
        } catch (Exception e) {
            System.out.println("Error while loading FSM" + e.getMessage());
        }
        return null;
    }
}
