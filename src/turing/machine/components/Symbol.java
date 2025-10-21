package turing.machine.components;

/**
 * @brief Represents a single-character tape symbol.
 *
 * This class encapsulates a single character that can appear on a Turing
 * machine tape. Symbols can be created from strings (must be length 1) or
 * directly from characters. Implements value semantics through
 * {@link #equals(Object)} and {@link #hashCode()}.
 */
public class Symbol {

  private final char id;

  /**
   * @brief Create a Symbol from a string.
   *
   * @param symbolId string containing exactly one character
   * @throws IllegalArgumentException if string length is not 1
   */
  public Symbol(String symbolId) {
    if (symbolId.length() > 1) {
      throw new IllegalArgumentException("symbol should be only one character: " + symbolId + " is not a single character");
    }
    this.id = symbolId.charAt(0);
  }

  /**
   * @brief Create a Symbol from a character.
   *
   * @param symbolId the character representing this symbol
   */
  public Symbol(char symbolId) {
    this.id = symbolId;
  }

  /**
   * @brief Get the symbol's character as a string.
   *
   * @return string containing just this symbol's character
   */
  public String getSymbolId() {
    return id + "";
  }

  /**
   * @brief Convert symbol to string representation.
   *
   * @return string containing just this symbol's character
   */
  @Override
  public String toString() {
    return this.id + "";
  }

  /**
   * @brief Check if this symbol equals another object.
   *
   * Two symbols are equal if they represent the same character.
   *
   * @param obj object to compare with
   * @return true if obj is a Symbol with the same character
   */
  @Override
  public boolean equals(Object obj) {
      if (this == obj) return true;
      if (!(obj instanceof Symbol)) return false;
      Symbol other = (Symbol) obj;
      return this.id == other.id;
  }

  /**
   * @brief Generate a hash code for this symbol.
   *
   * The hash code is based on the symbol's character to ensure
   * equals/hashCode contract.
   *
   * @return hash code value
   */
  @Override
  public int hashCode() {
      return Character.hashCode(id);
  }

}
