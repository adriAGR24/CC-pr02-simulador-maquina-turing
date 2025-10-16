package turing.machine.components;

import java.util.Arrays;

public class TransitionValue { 

  private final State state;
  private final WriteMove[] writeMoves;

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

  public State getState() {
    return this.state;
  }

  public WriteMove[] getWriteMoves() {
    return writeMoves;
  }

  @Override
  public String toString() {
    String writeMoves = Arrays.stream(this.writeMoves)
                          .map(WriteMove::toString)
                          .reduce((a, b) -> a + ", " + b)
                          .orElse("");
    return state + ", " + writeMoves;
  }

}