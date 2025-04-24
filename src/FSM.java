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

}
