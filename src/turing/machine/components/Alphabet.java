package turing.machine.components;

import java.util.ArrayList;
import java.util.HashSet;

public class Alphabet extends HashSet<Symbol> {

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

  public Alphabet() {}

}