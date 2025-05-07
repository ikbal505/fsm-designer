import java.util.ArrayList;
import java.util.List;

public class StateSequenceRunner {
    private FSM fsm;
    private List<String> stateSequence;
    private String currentState;
    private boolean accepted;

//constructor
    public StateSequenceRunner(FSM fsm) {
        this.fsm = fsm;
        this.stateSequence = new ArrayList<>();
        this.currentState = null;
        this.accepted = false;
    }

   //main method of StateSequenceRunner
    public List<String> stateSequenceRun(String input) { //input is symbols with no whitespaces
        // Clear the current sequence
        stateSequence.clear();

        // Check for initial state
        if (fsm.getInitialState() == null) {
            throw new IllegalStateException("FSM has no initial state"); //need to be caught in FSMDesigner
        }

        currentState = fsm.getInitialState();
        stateSequence.add(currentState);

        int iteration=0; //to keep the iteration count

        // Divide and process each symbol in input
        for (int i = 0; i < input.length(); i++) {
            String symbol = input.substring(i, i + 1).toUpperCase();

            iteration++;// increasing the iteration count

            // Check if the fsm contains symbol
            if (!fsm.containsSymbol(symbol)) {
                throw new IllegalArgumentException("Invalid symbol: " + symbol);
            }

           //get next state
            String nextState = fsm.getNextState(symbol, currentState);

            // If no transition matches, adds current state to stateSequence and loops to beginning
            if (nextState == null) {
                accepted = false;
                stateSequence.add(currentState);
                if (input.length()==iteration) return stateSequence; //preventing infinite loop after not finding any transition
                continue;
            }

            // if transition matches, update the current state and add it to the sequence
            currentState = nextState;
            stateSequence.add(currentState);
        }
        // Check if the final state is an accepting state
        accepted = fsm.isFinalState(currentState);
        return stateSequence;
    }

    //returns if the last state accepted or not
    public boolean isAccepted() {
        return accepted;
    }

    //returns the stateSequence list
    public List<String> getStateSequence() {
        return stateSequence;
    }

    //returns the finalState from stateSequence
    public String getFinalState() {
        if (stateSequence.isEmpty()) {
            return null;
        }
        return stateSequence.get(stateSequence.size() - 1);
    }

    //returns the stateSequence as a string followed by Yes/No
    public String getResult() {
        if (stateSequence.isEmpty()) {
            return "NO STATE SEQUENCE";
        }
        String result="";
        for (String state : stateSequence) {
            result+=state+" ";
        }
        result+=(accepted ? "YES" : "NO");
        return result;
    }
}
