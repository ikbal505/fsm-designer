import java.io.Serializable;
public class Transition implements Serializable  {
    private String symbol;         // the input symbol (e.g., 0, 1)
    private String currentState;    // current state (e.g., Q0)
    private String nextState;       // next state (e.g., Q1)
    // Constructor  defines a transition using input, current state, next state
    public Transition(String symbol, String currentState, String nextState) {
        // Null check is done here. I will later add full validation logic.
        if (symbol == null || currentState == null || nextState == null) {
            throw new IllegalArgumentException("Transition fields cannot be null.");
        }
        // Converting all to uppercase to make it case-insensitive
        this.symbol = symbol.trim().toUpperCase();
        this.currentState = currentState.trim().toUpperCase();// New line:remove extra spaces and ensure uppercase to avoid case mismatches
        this.nextState = nextState.trim().toUpperCase();

        // Later I will add a method like isValid() to check if values are alphanumeric
    }
public String getSymbol() {
    return symbol;
}

public String getCurrentState() {
    return currentState;
}

public String getNextState() {
    return nextState;}

public boolean isValid() {
    return isValidSymbol(symbol) && isAlphaNumeric(currentState) && isAlphaNumeric(nextState);
}
private boolean isAlphaNumeric(String str) {
    return str != null && str.matches("[a-zA-Z0-9]+");
}
private boolean isValidSymbol(String str){ //isAlphaNumeric was not checking if a symbol is longer than 1 letter, so I added this method
        return str != null && str.length() == 1 && str.matches("[a-zA-Z0-9]");
}
public boolean matches(String inputSymbol, String current) {
    return this.symbol.equalsIgnoreCase(inputSymbol) &&
            this.currentState.equalsIgnoreCase(current);
}
@Override
public String toString() {
    return symbol + " " + currentState + " -> " + nextState;}}


