import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class FSM implements Serializable {
    //The Backbone class of this project
    //Will contain symbols,states,transitions and final states

    //fields
    private Set<String> symbols;
    private Set<String> states;
    private List<Transition> transitions;
    private String initialState;
    private Set<String> finalStates;

    //constructor
    public FSM() {
        symbols = new HashSet<>();
        states=new HashSet<>();
        transitions=new ArrayList<>();
        initialState=null;
        finalStates=new HashSet<>();
    }

    //getters and setters
    public Set<String> getSymbols() {
        return symbols;
    }
    public void setSymbols(Set<String> symbols) {
        this.symbols = symbols;
    }
    public Set<String> getStates() {
        return states;
    }
    public void setStates(Set<String> states) {
        this.states = states;
    }
    public List<Transition> getTransitions() {
        return transitions;
    }
    public void setTransitions(List<Transition> transitions) {
        this.transitions = transitions;
    }
    public String getInitialState() {
        return initialState;
    }
    public void setInitialState(String initialState) {
        this.initialState = initialState.toUpperCase();
    }
    public Set<String> getFinalStates() {
        return finalStates;
    }
    public void setFinalStates(Set<String> finalStates) {
        this.finalStates = finalStates;
    }
    //methods

    //adds a new transition to Transitions list
    public void addTransition(Transition transition) {
        this.transitions.add(transition);
    }
    //adding a new symbol
    public void addSymbol(String symbol) {
        if (symbol == null || symbol.length() != 1 || !symbol.matches("[a-zA-Z0-9]")) { //checking if the symbol is in correct format
            throw new IllegalArgumentException("Symbol must be a single alphanumeric character.");
        }
        symbols.add(symbol.toUpperCase());
    }
    //adding a new final state
    public void addFinalState(String state) {
        finalStates.add(state.toUpperCase());
    }

    //check if set contains a state,symbol or final state
    public boolean containsState(String state) {
        return states.contains(state.toUpperCase());
    }
    public boolean containsSymbol(String symbol) {
        return symbols.contains(symbol.toUpperCase());
    }
    public boolean isFinalState(String state) {
        return finalStates.contains(state.toUpperCase());
    }

    public String getNextState(String symbol,String currentState){
        String lowercaseSymbol = symbol.toLowerCase();
        String uppercaseCurrentState = currentState.toUpperCase();
        // iterate over transitions to find a matching transition
        for (Transition transition : transitions) {
            if (transition.getSymbol().equals(lowercaseSymbol) && transition.getCurrentState().equals(uppercaseCurrentState)) {
                return transition.getNextState();  // return the next state if transition found
            }
        }
        return null; //returns null if no transition found
    }

    //clear the FSM
    public void clear() {
        symbols.clear();
        states.clear();
        finalStates.clear();
        transitions.clear();
        initialState = null;
    }
    public void copyFrom(FSM other) {
        this.symbols = new HashSet<>(other.symbols);
        this.states = new HashSet<>(other.states);
        this.transitions = new ArrayList<>(other.transitions);
        this.initialState = other.initialState;
        this.finalStates = new HashSet<>(other.finalStates);
    }
    public String execute(String input) {
        if (initialState == null) {
            throw new IllegalStateException("Initial state is not set.");
        }

        String currentState = initialState;
        for (char ch : input.toCharArray()) {
            String symbol = String.valueOf(ch).toUpperCase();
            if (!symbols.contains(symbol)) {
                return "Rejected: Symbol '" + symbol + "' not in alphabet.";
            }

            String nextState = getNextState(symbol, currentState);
            if (nextState == null) {
                return "Rejected: No transition from state '" + currentState + "' on symbol '" + symbol + "'";
            }
            currentState = nextState;
        }

        return isFinalState(currentState)
                ? "Accepted: Reached final state '" + currentState + "'"
                : "Rejected: Ended on non-final state '" + currentState + "'";
    }
    public void addState(String state) {
        if (state == null || state.trim().isEmpty()) {
            throw new IllegalArgumentException("State cannot be null or empty.");
        }
        states.add(state.toUpperCase());
    }
    @Override
    public String toString() { //String method to print FSM details
        //not an efficient way to concatenate Strings, but we are not working on too much data so I didn't use String builder for code readability
        String symbolsf="";
        for (String symbol:symbols){
            symbolsf+=symbol+" ";
        }
        String statesf="";
        for (String states:states){
            statesf+=states+" ";
        }
        String transitionsf="";
        for (Transition transition:transitions){
            transitionsf+=" {"+transition.toString()+"} ";
        }
        String finalstatesf="";
        for (String finalstate:finalStates){
            finalstatesf +=finalstate+" ";
        }
        return "FSM{\n" +
                "symbols=[" + symbolsf + "]\n"+
                "states=[" + statesf + "]\n"+
                "transitions=[" + transitionsf + "]\n"+
                "initialState=" + initialState + "\n"+
                "finalStates=" + finalstatesf + "\n"+
                "}";
    }
    public void compileFSM(String fileName) {
        FSMSerializer.compileFSM(this, fileName);
    }
    public static FSM loadFSM(String fileName) {
        return FSMSerializer.loadFSM(fileName);
    }
    public void clearFSM() {
        clear();
        System.out.println("FSM cleared.");
    }
    public void printFSM() {
        System.out.println(this.toString());
    }
    public void executeFSM(String input) {
        String result = execute(input);
        System.out.println(result);
    }
}
