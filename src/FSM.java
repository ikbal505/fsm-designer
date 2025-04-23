import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FSM implements Serializable {
    private Set<String> symbols;
    private Set<String> states;
    private List<Transition> transitions;
    private String initialState;
    private Set<String> finalStates;
    public FSM() {
        symbols = new HashSet<>();
        states=new HashSet<>();
        transitions=new ArrayList<>();
        initialState=null;
        finalStates=new HashSet<>();
    }
    //The Backbone class of this project
    //Will contain symbols,states,transitions and final states

    // adding 4 methods
    public void addSymbol(String symbol) {
        if (symbol != null && symbol.matches("[a-zA-Z0-9]+")) {
            if (!symbols.add(symbol.toUpperCase())) {
                System.out.println("Warning Symbol '" + symbol + "' already exists.");
            }
        } else {
            System.out.println("Error:Invalid symbol'" + symbol + "'. Must be alphanumeric.");
        }
    }
    public void addState(String state) {
        if (state != null && state.matches("[a-zA-Z0-9]+")) {
            if (!states.add(state.toUpperCase())) {
                System.out.println("Warning: State '" + state + "' already exists.");
            }
        } else {
            System.out.println("Error: Invalid state '" + state + "'. Must be alphanumeric.");
        }
    }public void setInitialState(String state) {
        if (state != null && state.matches("[a-zA-Z0-9]+")) {
            initialState = state.toUpperCase();
            addState(initialState);;
        } else {
            System.out.println("Error: Invalid initial state.");
        }
    }
    public void addTransition(Transition t) {
        if (symbols.contains(t.getSymbol()) && states.contains(t.getCurrentState()) && states.contains(t.getNextState())) {
            transitions.add(t);
        } else {
            System.out.println("Error: Invalid transition. Symbol or state(s) not defined.");
        }
    }

}
