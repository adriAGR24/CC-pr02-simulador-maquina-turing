package turing.machine.components;

public enum Movement {
  LEFT('L'),
  RIGHT('R'),
  STAY('S');

  private final char movement;

  private Movement(char movement) {
    this.movement = movement;
  }

  public char getMovement() {
    return movement;
  }

  public static Movement fromChar(char c) {
    for (Movement m : values()) 
      if (m.movement == c) return m;
    throw new IllegalArgumentException("Invalid movement: " + c);
  }

  public static Movement fromString(String s) {
    if (s == null || s.length() != 1)
      throw new IllegalArgumentException("Invalid movement: " + s);
    return fromChar(s.charAt(0));
  }
}
