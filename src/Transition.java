import java.io.Serializable;
public class Transition implements Serializable {
    private String symbol;         // input karakteri (örn 0, 1) // the input symbol (e.g., 0, 1)
    private String currentState;   // geçerli durum (örn Q0) // current state (e.g., Q0)
    private String nextState;      // geçilecek durum (örn Q1) // next state (e.g., Q1)
    // Constructor - defines a transition using input, current state, next state
    public Transition(String symbol, String currentState, String nextState) {
        // NOTE: Null check is done here. I will later add full validation logic.
        if (symbol == null || currentState == null || nextState == null) {
            throw new IllegalArgumentException("Transition fields cannot be null.");
        }
        // Check for validation of symbol,currentState,nextState
        if (!isValidSymbol(symbol)) {
            throw new IllegalArgumentException("Invalid symbol: must be a single alphanumeric character: "+symbol);
        }
        if (!isAlphaNumeric(currentState)) {
            throw new IllegalArgumentException("Invalid current state: must be alphanumeric: "+currentState);
        }
        if (!isAlphaNumeric(nextState)) {
            throw new IllegalArgumentException("Invalid next state: must be alphanumeric: "+nextState);
        }

        // Converting all to uppercase to make it case-insensitive
        this.symbol = symbol.trim().toUpperCase();
        this.currentState = currentState.trim().toUpperCase();
        this.nextState = nextState.trim().toUpperCase();

    }
    public String getSymbol() {
    return symbol;
}

    public String getCurrentState() {
    return currentState;
}

    public String getNextState() {
    return nextState;}

    private boolean isAlphaNumeric(String str) {
    return str != null && str.matches("[a-zA-Z0-9]+");
    }
    private boolean isValidSymbol(String str){
        return str != null && str.matches("[a-zA-Z0-9]");
    }
    public boolean matches(String inputSymbol, String current) {
        return this.symbol.equalsIgnoreCase(inputSymbol) &&
            this.currentState.equalsIgnoreCase(current);
    }
    @Override
    public String toString() {
        return symbol + " " + currentState + " " + nextState;
    }
}


