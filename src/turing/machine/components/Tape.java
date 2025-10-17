package turing.machine.components;

import java.util.HashMap;
import java.util.Map;

public class Tape {

  private final Map<Integer, Symbol> tape;
  private int headPosition;
  private final Symbol blankSymbol;

  public Tape(String inputString, Symbol blankSymbol) {
    this.blankSymbol = blankSymbol;
    this.headPosition = 0;
    this.tape = new HashMap<>();

    for (int i = 0; i < inputString.length(); ++i) {
      tape.put(i, new Symbol(inputString.charAt(i)));
    }
  }

  public Symbol read() {
    return tape.getOrDefault(headPosition, blankSymbol);
  }

  public void write(Symbol symbol) {
    tape.put(headPosition, symbol);
  }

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

  public void update(Symbol writeSymbol, Movement movement) {
    write(writeSymbol);
    move(movement);
  }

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
