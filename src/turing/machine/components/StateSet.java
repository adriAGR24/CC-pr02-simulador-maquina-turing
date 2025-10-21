package turing.machine.components;

import java.util.*;

import java.util.HashSet;

/**
 * @brief A set of {@link State} objects used to represent state collections.
 *
 * This class extends {@link java.util.HashSet} to store states and provides
 * a constructor that creates states from an array of state identifiers.
 * Used to represent the set of all states (Q) and the set of final states (F)
 * in a Turing machine.
 */
public class StateSet extends HashSet<State> {

  /**
   * @brief Construct a StateSet from an array of state identifiers.
   *
   * Each string in the array is used to create a {@link State} object
   * and all states are added to the set.
   *
   * @param stateArray array of state identifiers
   */
  public StateSet(String[] stateArray) {
    ArrayList<State> stateList = new ArrayList<State>();
    for (String state : stateArray) {
      stateList.add(new State(state));
    }
    super.addAll(stateList);
  }

  /**
   * @brief Default constructor creating an empty state set.
   */
  public StateSet() {}
  
}
