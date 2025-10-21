package turing.machine.components;

/**
 * @brief Container for multiple {@link Tape} instances representing the
 *        set of tapes used by a multi-tape Turing machine.
 *
 * The first tape is initialized with the input string; additional tapes are
 * created empty and filled with the blank symbol.
 */

public class MultiTape {

  private final Tape[] tapeArray;

  /**
   * @brief Create a MultiTape structure with the specified number of tapes.
   *
   * The first tape will contain the provided input string. All other tapes
   * are created empty and use the provided blank symbol.
   *
   * @param inputString initial content for tape 0
   * @param blankSymbol symbol representing blank cells
   * @param numberOfTapes total number of tapes to allocate
   */
  public MultiTape(String inputString, Symbol blankSymbol, int numberOfTapes) {
    Tape[] tapes = new Tape[numberOfTapes];
    for (int i = 0; i < numberOfTapes; ++i) {
      if (i == 0)
        tapes[i] = new Tape(inputString, blankSymbol);
      else
        tapes[i] = new Tape("", blankSymbol);
    }
    this.tapeArray = tapes;
  }

  /**
   * @brief Read the current symbol under the head of every tape.
   *
   * @return array with one {@link Symbol} per tape in tape order
   */
  public Symbol[] readAll() {
    Symbol[] readSymbols = new Symbol[tapeArray.length];
    for (int i = 0; i < tapeArray.length; ++i)
      readSymbols[i] = tapeArray[i].read();
    return readSymbols;
  }

  /**
   * @brief Apply a sequence of write and move actions, one per tape.
   *
   * The length of the provided array must match the number of tapes. Each
   * element contains the symbol to write and the head movement to perform on
   * the corresponding tape.
   *
   * @param writeMoves array of {@link WriteMove} actions, one per tape
   * @throws IllegalArgumentException if the array length does not match the number of tapes
   */
  public void updateAll(WriteMove[] writeMoves) {
    if (tapeArray.length != writeMoves.length)
      throw new IllegalArgumentException("number of write and move actions must be equal to the number of tapes");
    for (int i = 0; i < tapeArray.length; ++i)
      tapeArray[i].update(writeMoves[i].getOutputSymbol(), writeMoves[i].getMovement());
  }

  /**
   * @brief Produce a human-readable representation of all tapes.
   *
   * The output labels the first tape as "Main Tape" and subsequent tapes as
   * "Auxiliar Tapes" and uses each tape's {@link Tape#toString()} output.
   *
   * @return formatted multi-line string describing all tapes
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < tapeArray.length; ++i) {
      if (i == 0) sb.append("Main Tape:").append('\n');
      if (i == 1) sb.append('\n').append("Auxiliar Tapes:").append('\n');
      sb.append(tapeArray[i]);
      if (i < tapeArray.length - 1) sb.append('\n');
    }
    return sb.toString();
  }

}