package turing.machine.components;

import java.util.Arrays;
import java.util.Objects;

/**
 * @brief The condition part of a transition rule.
 *
 * Represents the "left side" of a transition rule, consisting of the current
 * state and the symbols being read from each tape. Used as keys in the
 * transition function map to find applicable transitions. Implements value
 * semantics via {@link #equals(Object)} and {@link #hashCode()}.
 */
public class TransitionKey {

  private final State state;
  private final Symbol[] inputSymbols;

  /**
   * @brief Create a transition key from strings.
   *
   * Constructs symbols from the provided string array.
   *
   * @param state current machine state
   * @param inputSymbols array of symbol strings, one per tape
   * @throws IllegalArgumentException if any string is not a valid symbol
   */
  public TransitionKey(State state, String[] inputSymbols) {
    this.state = state;
    
    Symbol[] symbols = new Symbol[inputSymbols.length];
    for (int i = 0; i < inputSymbols.length; ++i)
      symbols[i] = new Symbol(inputSymbols[i]);
    this.inputSymbols = symbols;
  }

  /**
   * @brief Create a transition key from existing symbols.
   *
   * @param state current machine state
   * @param inputSymbols array of symbols being read, one per tape
   */
  public TransitionKey(State state, Symbol[] inputSymbols) {
    this.state = state;
    this.inputSymbols = inputSymbols;
  }

  /**
   * @brief Get the current state component.
   *
   * @return state part of this transition key
   */
  public State getState() {
    return state;
  }

  /**
   * @brief Get the symbols being read from each tape.
   *
   * @return array of symbols, one per tape
   */
  public Symbol[] getInputSymbols() {
    return inputSymbols;
  }

  /**
   * @brief Convert to string in format "state, (symbol1, symbol2, ...)"
   *
   * @return formatted string representation
   */
  @Override
  public String toString() {
    String inputSymbols = Arrays.stream(this.inputSymbols)
                            .map(Symbol::toString)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("");
    return state + ", " + "(" + inputSymbols + ")";
  }

  /**
   * @brief Compare this key with another object for equality.
   *
   * Keys are equal if they have the same state and sequence of input symbols.
   *
   * @param obj object to compare with
   * @return true if obj is a TransitionKey with same state and symbols
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    TransitionKey other = (TransitionKey) obj;
    return Objects.equals(state, other.state) &&
           Arrays.equals(inputSymbols, other.inputSymbols);
  }

  /**
   * @brief Generate a hash code consistent with equals().
   *
   * Hash combines the state's hash with the array hash of input symbols.
   *
   * @return hash code value
   */
  @Override
  public int hashCode() {
    int result = Objects.hash(state);
    result = 31 * result + Arrays.hashCode(inputSymbols);
    return result;
  }

}