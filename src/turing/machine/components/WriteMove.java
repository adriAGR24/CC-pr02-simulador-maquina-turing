package turing.machine.components;

/**
 * @brief A combined write and move operation for one tape.
 *
 * Represents the atomic operation performed on a single tape during a
 * transition: writing a new symbol at the current head position and
 * then moving the head. These operations are always performed together
 * in this order.
 */
public class WriteMove {

  private final Symbol outputSymbol;
  private final Movement movement;

  /**
   * @brief Create a write-move operation pair.
   *
   * @param outputSymbol symbol to write at current position
   * @param movement direction to move head after writing
   */
  public WriteMove(Symbol outputSymbol, Movement movement) {
    this.outputSymbol = outputSymbol;
    this.movement = movement;
  }

  /**
   * @brief Get the symbol to write.
   *
   * @return symbol that will be written at current position
   */
  public Symbol getOutputSymbol() {
    return outputSymbol;
  }

  /**
   * @brief Get the movement direction.
   *
   * @return direction head will move after writing
   */
  public Movement getMovement() {
    return movement;
  }

  /**
   * @brief Format as "(symbol, direction)".
   *
   * @return string representation of write-move pair
   */
  @Override
  public String toString() {
    return "(" + outputSymbol + ", " + movement.getMovement() + ")";
  }
  
}
