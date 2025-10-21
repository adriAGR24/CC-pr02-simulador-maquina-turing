package turing.machine.components;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * @brief Represents a set of tape symbols (alphabet).
 *
 * This class extends {@link java.util.HashSet} to store {@link Symbol}
 * instances. It provides a constructor that accepts an array of string
 * representations of symbols and validates that each element is a single
 * character symbol.
 */
public class Alphabet extends HashSet<Symbol> {

  /**
   * @brief Construct an Alphabet from an array of symbol strings.
   *
   * Each string must represent a single character. If any string is longer
   * than one character this constructor throws IllegalArgumentException.
   *
   * @param symbolArray array of symbol strings
   * @throws IllegalArgumentException if any element is not a single character
   */
  public Alphabet(String[] symbolArray) throws IllegalArgumentException {
    ArrayList<Symbol> symbolList = new ArrayList<Symbol>();
    for (String symbol : symbolArray) {
      try {
        symbolList.add(new Symbol(symbol));
      } catch (IllegalArgumentException error) {
        throw new IllegalArgumentException("alphabet should only contain symbols: " + symbol + " is not a single character");
      }
    }
    super.addAll(symbolList);
  }

  /**
   * @brief Default empty alphabet constructor.
   */
  public Alphabet() {}

}