package turing.machine.components;

/**
 * @brief Represents possible head movements on a tape.
 *
 * The enum values correspond to moving left, moving right or staying in place.
 */

public enum Movement {
  LEFT('L'),
  RIGHT('R'),
  STAY('S');

  private final char movement;

  private Movement(char movement) {
    this.movement = movement;
  }

  /**
   * @brief Returns the raw character used to represent this movement.
   *
   * @return character code (e.g. 'L', 'R', 'S')
   */
  public char getMovement() {
    return movement;
  }

  /**
   * @brief Parse a Movement from a single character.
   *
   * @param c character representing the movement
   * @return corresponding Movement enum value
   * @throws IllegalArgumentException if the character is not a valid movement
   */
  public static Movement fromChar(char c) {
    for (Movement m : values()) 
      if (m.movement == c) return m;
    throw new IllegalArgumentException("Invalid movement: " + c);
  }

  /**
   * @brief Parse a Movement from a one-character string.
   *
   * @param s a string of length 1 containing the movement character
   * @return corresponding Movement enum value
   * @throws IllegalArgumentException if s is null, length != 1 or invalid
   */
  public static Movement fromString(String s) {
    if (s == null || s.length() != 1)
      throw new IllegalArgumentException("Invalid movement: " + s);
    return fromChar(s.charAt(0));
  }
}
