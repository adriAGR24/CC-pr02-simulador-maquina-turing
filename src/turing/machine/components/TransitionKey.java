package turing.machine.components;

import java.util.Arrays;
import java.util.Objects;

public class TransitionKey {

  private final State state;
  private final Symbol[] inputSymbols;

  public TransitionKey(State state, String[] inputSymbols) {
    this.state = state;
    
    Symbol[] symbols = new Symbol[inputSymbols.length];
    for (int i = 0; i < inputSymbols.length; ++i)
      symbols[i] = new Symbol(inputSymbols[i]);
    this.inputSymbols = symbols;
  }

  public TransitionKey(State state, Symbol[] inputSymbols) {
    this.state = state;
    this.inputSymbols = inputSymbols;
  }

  public State getState() {
    return state;
  }

  public Symbol[] getInputSymbols() {
    return inputSymbols;
  }

  @Override
  public String toString() {
    String inputSymbols = Arrays.stream(this.inputSymbols)
                            .map(Symbol::toString)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("");
    return state + ", " + "(" + inputSymbols + ")";
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    TransitionKey other = (TransitionKey) obj;
    return Objects.equals(state, other.state) &&
           Arrays.equals(inputSymbols, other.inputSymbols);
  }

  @Override
  public int hashCode() {
    int result = Objects.hash(state);
    result = 31 * result + Arrays.hashCode(inputSymbols);
    return result;
  }

}