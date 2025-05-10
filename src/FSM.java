import java.io.Serializable;
import java.util.*;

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
    public void addTransition(Transition transition) { //will improve
        this.transitions.add(transition);
    }
    //adding a new symbol
    public void addSymbol(String symbol) { //will improve **
        if (symbol == null || symbol.length() != 1 || !symbol.matches("[a-zA-Z0-9]")) { //checking if the symbol is in correct format
            throw new IllegalArgumentException("invalid symbols "+ symbol);
        }
        symbols.add(symbol.toUpperCase());
    }
    //adding a new final state
    public void addFinalState(String state) { //will improve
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
        String uppercaseSymbol = symbol.toUpperCase(Locale.ENGLISH);
        String uppercaseCurrentState = currentState.toUpperCase(Locale.ENGLISH);
        // iterate over transitions to find a matching transition
        for (Transition transition : transitions) {
            if (transition.getSymbol().equals(uppercaseSymbol) && transition.getCurrentState().equals(uppercaseCurrentState)) {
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

    public void addState(String state) {
        if (state == null || state.trim().isEmpty() || !state.matches("[a-zA-Z0-9]+")) {
            throw new IllegalArgumentException("State cannot be null or empty.");
        }
        states.add(state.toUpperCase());
    }
    @Override
    public String toString() { //String method to print FSM details
        //improved toString method
        String symbolsf = String.join(" ", symbols);
        String statesf = String.join(" ", states);
        String transitionsf="";
        for (Transition transition:transitions){
            transitionsf+=transition.toString()+",";
        }
        if (!transitionsf.isEmpty()) { //remove the "," at the end of transitions if the list is not empty
            transitionsf = transitionsf.substring(0, transitionsf.length() - 1);
        }
        String finalstatesf = String.join(" ", finalStates);
        return "SYMBOLS {" + symbolsf + "}\n"+
                "STATES {" + statesf + "}\n"+
                "INITIAL STATE " + initialState + "\n"+
                "FINAL STATES {" + finalstatesf + "}\n"+
                "TRANSITIONS " + transitionsf;
    }
}
