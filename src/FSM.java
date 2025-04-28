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
        this.initialState = initialState;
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
        if(!symbol.matches("[a-zA-Z0-9]")) throw new IllegalArgumentException();  //FSMDesigner class should catch the exception*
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
        return null; // I will update the method it will return null for now.
    }

    //clear the FSM
    public void clear() {
        symbols.clear();
        states.clear();
        finalStates.clear();
        transitions.clear();
        initialState = null;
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
        return "FSM{\n" +
                "symbols=[" + symbols + "]\n"+
                "states=[" + states + "]\n"+
                "transitions=[" + transitions + "]\n"+
                "initialState=" + initialState + "\n"+
                "finalStates=" + finalStates + "\n"+
                "}";
    }
}
