import java.io.*;

public class FSMSerializer{
    public static void  compileFSM(FSM fsm,String fileName){
        if(fileName==null || fileName.trim().isEmpty()){
            System.out.println("Error:Invalid filename");
            return;
        }
        try{
            FileOutputStream fileOut=new FileOutputStream(fileName);
            ObjectOutputStream out= new ObjectOutputStream(fileOut);
            out.writeObject(fsm);
            out.close();
            fileOut.close();
            System.out.println("Successfully compiled FSM");
        } catch (IOException e) {
            System.out.println("Error while compile FSM");
        }
    }
}
