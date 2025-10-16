package turing.machine.components;

public class Symbol {

  private final char id;

  public Symbol(String symbolId) {
    if (symbolId.length() > 1) {
      throw new IllegalArgumentException("symbol should be only one character: " + symbolId + " is not a single character");
    }
    this.id = symbolId.charAt(0);
  }

  public Symbol(char symbolId) {
    this.id = symbolId;
  }

  public String getSymbolId() {
    return id + "";
  }

  @Override
  public String toString() {
    return this.id + "";
  }

  @Override
  public boolean equals(Object obj) {
      if (this == obj) return true;
      if (!(obj instanceof Symbol)) return false;
      Symbol other = (Symbol) obj;
      return this.id == other.id;
  }

  @Override
  public int hashCode() {
      return Character.hashCode(id);
  }

}
