package turing.machine.components;

import java.util.Arrays;

/**
 * @brief The action part of a transition rule.
 *
 * Represents the "right side" of a transition rule, consisting of the next
 * state to enter and an array of {@link WriteMove} operations specifying what
 * to write and how to move on each tape.
 */
public class TransitionValue { 

  private final State state;
  private final WriteMove[] writeMoves;

  /**
   * @brief Create a transition value from string arrays.
   *
   * Each inner array in writeMoveStrings must contain exactly two elements:
   * - Element 0: The symbol to write (single character)
   * - Element 1: The movement direction (L, R, or S)
   *
   * @param state next state to transition to
   * @param writeMoveStrings array of [symbol, movement] string arrays
   * @throws IllegalArgumentException if any string is invalid
   */
  public TransitionValue(State state, String[][] writeMoveStrings) {
    this.state = state;

    WriteMove[] writeMoves = new WriteMove[writeMoveStrings.length];
    for (int i = 0; i < writeMoveStrings.length; ++i) {
      String[] writeMove = writeMoveStrings[i];
      Symbol outputSymbol = new Symbol(writeMove[0]);
      Movement movement = Movement.fromString(writeMove[1]);
      writeMoves[i] = new WriteMove(outputSymbol, movement);
    }
    this.writeMoves = writeMoves;
  }

  /**
   * @brief Get the next state to transition to.
   *
   * @return the target state
   */
  public State getState() {
    return this.state;
  }

  /**
   * @brief Get the write/move operations for each tape.
   *
   * @return array of write/move pairs, one per tape
   */
  public WriteMove[] getWriteMoves() {
    return writeMoves;
  }

  /**
   * @brief Convert to string in format "state, (symbol1,move1), (symbol2,move2), ..."
   *
   * @return formatted string representation
   */
  @Override
  public String toString() {
    String writeMoves = Arrays.stream(this.writeMoves)
                          .map(WriteMove::toString)
                          .reduce((a, b) -> a + ", " + b)
                          .orElse("");
    return state + ", " + writeMoves;
  }

}