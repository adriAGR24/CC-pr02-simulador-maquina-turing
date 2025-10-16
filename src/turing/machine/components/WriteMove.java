package turing.machine.components;

public class WriteMove {

  private final Symbol outputSymbol;
  private final Movement movement;

  public WriteMove(Symbol outputSymbol, Movement movement) {
    this.outputSymbol = outputSymbol;
    this.movement = movement;
  }

  public Symbol getOutputSymbol() {
    return outputSymbol;
  }

  public Movement getMovement() {
    return movement;
  }

  @Override
  public String toString() {
    return "(" + outputSymbol + ", " + movement.getMovement() + ")";
  }
  
}
