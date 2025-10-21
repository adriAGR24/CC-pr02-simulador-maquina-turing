package turing.machine.components;

import java.util.HashMap;
import java.util.Map;

/**
 * @brief Represents an infinite tape for a Turing machine.
 *
 * Models an infinite tape with a movable head and a designated blank symbol.
 * The tape is sparse (only non-blank cells are stored) and extends
 * infinitely in both directions. Tracks the current head position and
 * provides operations to read/write symbols and move the head.
 */
public class Tape {

  private final Map<Integer, Symbol> tape;
  private int headPosition;
  private final Symbol blankSymbol;

  /**
   * @brief Initialize tape with input string and blank symbol.
   *
   * Creates a tape with the input string starting at position 0,
   * head at position 0, and specified blank symbol for empty cells.
   *
   * @param inputString initial tape contents
   * @param blankSymbol symbol to use for empty cells
   */
  public Tape(String inputString, Symbol blankSymbol) {
    this.blankSymbol = blankSymbol;
    this.headPosition = 0;
    this.tape = new HashMap<>();

    for (int i = 0; i < inputString.length(); ++i) {
      tape.put(i, new Symbol(inputString.charAt(i)));
    }
  }

  /**
   * @brief Read symbol at current head position.
   *
   * Returns blank symbol if position has never been written.
   *
   * @return symbol at head position
   */
  public Symbol read() {
    return tape.getOrDefault(headPosition, blankSymbol);
  }

  /**
   * @brief Write symbol at current head position.
   *
   * @param symbol symbol to write
   */
  public void write(Symbol symbol) {
    tape.put(headPosition, symbol);
  }

  /**
   * @brief Move tape head according to movement direction.
   *
   * @param movement direction to move (LEFT, RIGHT, or STAY)
   */
  public void move(Movement movement) {
    switch (movement) {
      case LEFT:
        --headPosition;
        break;
      case RIGHT:
        ++headPosition;
        break;
      case STAY:
        break;
    }
  }

  /**
   * @brief Write symbol and move head in one operation.
   *
   * Convenience method combining {@link #write(Symbol)} and
   * {@link #move(Movement)}.
   *
   * @param writeSymbol symbol to write at current position
   * @param movement direction to move after writing
   */
  public void update(Symbol writeSymbol, Movement movement) {
    write(writeSymbol);
    move(movement);
  }

  /**
   * @brief Convert tape contents to string representation.
   *
   * Shows all non-blank symbols from leftmost to rightmost written position,
   * with current head position marked by square brackets [].
   *
   * @return formatted string showing tape contents and head position
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    int min = Math.min(headPosition, tape.keySet().stream().min(Integer::compareTo).orElse(headPosition));
    int max = Math.max(headPosition, tape.keySet().stream().max(Integer::compareTo).orElse(headPosition));
    for (int i = min; i <= max; ++i) {
      if (i == headPosition) sb.append("[");
      sb.append(tape.getOrDefault(i, blankSymbol).toString());
      if (i == headPosition) sb.append("]");
    }
    return sb.toString();
  }
}
