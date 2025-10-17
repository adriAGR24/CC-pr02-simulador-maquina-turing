package turing.machine.components;

public class MultiTape {

  private final Tape[] tapeArray;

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

  public Symbol[] readAll() {
    Symbol[] readSymbols = new Symbol[tapeArray.length];
    for (int i = 0; i < tapeArray.length; ++i)
      readSymbols[i] = tapeArray[i].read();
    return readSymbols;
  }

  public void updateAll(WriteMove[] writeMoves) {
    if (tapeArray.length != writeMoves.length)
      throw new IllegalArgumentException("number of write and move actions must be equal to the number of tapes");
    for (int i = 0; i < tapeArray.length; ++i)
      tapeArray[i].update(writeMoves[i].getOutputSymbol(), writeMoves[i].getMovement());
  }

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