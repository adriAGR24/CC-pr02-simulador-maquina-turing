package turing.machine.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import turing.machine.components.Alphabet;
import turing.machine.components.StateSet;
import turing.machine.components.State;
import turing.machine.components.Symbol;
import turing.machine.components.Transition;
import turing.machine.components.TransitionKey;
import turing.machine.components.TransitionValue;
import turing.machine.components.WriteMove;
import turing.machine.core.MultiTapeTuringMachine;

/**
 * @brief Parser for Turing machine definition files.
 *
 * This class reads a text file defining a multi-tape Turing machine and
 * constructs a {@link MultiTapeTuringMachine} instance. The expected file
 * format has one component per line in order:
 * 1. Set of states (Q)
 * 2. Input alphabet (Σ)
 * 3. Tape alphabet (Γ)
 * 4. Initial state (s)
 * 5. Blank symbol (b)
 * 6. Set of final states (F)
 * 7. Number of tapes
 * 8+. Transition rules, one per line
 *
 * Lines starting with # are treated as comments. Components on each line
 * are separated by whitespace.
 */
public class ReadMultiTapeTuringMachine {

  /**
   * @brief Read and parse a Turing machine definition file.
   *
   * Reads the file line by line, parsing each component of the machine
   * definition. Performs validation to ensure the machine is well-formed.
   *
   * @param fileRoute path to the definition file
   * @return constructed and validated Turing machine
   * @throws IOException if file cannot be read
   * @throws IllegalArgumentException if machine definition is invalid
   */
  public static MultiTapeTuringMachine readFile(String fileRoute) throws IOException {
    BufferedReader br;
    try {
      br = new BufferedReader(new FileReader(fileRoute));
    } catch (IOException error) {
      throw new IOException("couldn't read file " + fileRoute);
    }

    String line;
    try {
      while ((line = br.readLine()).startsWith("#"));
    } catch (NullPointerException error) {
      br.close();
      throw new IllegalArgumentException("no set of states declared in input file");
    }
    if (line.trim().length() == 0) {
      br.close();
      throw new IllegalArgumentException("no set of states declared in input file");
    }
    StateSet stateSet = new StateSet(line.trim().split("\\s+"));

    line = checkMandatoryLine("no input alphabet declared in input file", br);
    Alphabet inputAlphabet = new Alphabet(line.trim().split("\\s+"));

    line = checkMandatoryLine("no tape alphabet declared in input file", br);
    Alphabet tapeAlphabet = new Alphabet(line.trim().split("\\s+"));

    line = checkMandatoryLine("no initial state declared in input file", br);
    if (line.trim().split("\\s+").length > 1) {
      throw new IllegalArgumentException("only one state can be the initial state: " + line.trim() + " declared");
    }
    State initialState = new State(line.trim());

    line = checkMandatoryLine("no blank symbol declared in input file", br);
    if (line.trim().split("\\s+").length > 1) {
      throw new IllegalArgumentException("only one symbol can be the blank symbol: " + line.trim() + " declared");
    }
    Symbol blankSymbol = new Symbol(line.trim());

    line = checkMandatoryLine("no final state set declared in input file", br);
    StateSet finalStateSet = new StateSet(line.trim().split("\\s+"));

    line = checkMandatoryLine("no final state set declared in input file", br);
    if (line.trim().split("\\s+").length > 1) {
      throw new IllegalArgumentException("there can only be a certain number of tapes: " + line.trim() + " declared");
    }
    int numberOfTapes;
    try {
      numberOfTapes = Integer.parseInt(line.trim());
    } catch (Exception error) {
      throw new IllegalArgumentException("invalid number of tapes: " + line.trim() + " declared");
    }

    ArrayList<Transition> transitions = new ArrayList<Transition>();
    while ((line = br.readLine()) != null) {
      line = line.trim();
      if (line.length() == 0)
        continue;
      String[] transitionArray = line.split("\\s+");
      if (transitionArray.length != (3 * numberOfTapes + 2)) {
        br.close();
        throw new IllegalArgumentException("transition with invalid number of elements declared in input file");
      }
      TransitionKey key = new TransitionKey(new State(transitionArray[0]), Arrays.copyOfRange(transitionArray, 1, numberOfTapes + 1));
      String[][] writeMoves = new String[numberOfTapes][2];
      for (int i = numberOfTapes + 2, j = 0; i < transitionArray.length; i += 2, ++j)
        writeMoves[j] = new String[] {transitionArray[i], transitionArray[i + 1]};
      TransitionValue value = new TransitionValue(new State(transitionArray[numberOfTapes + 1]), writeMoves);
      transitions.add(new Transition(key, value));
    }
    br.close();
    return checkValidMachine(stateSet, inputAlphabet, tapeAlphabet, initialState, blankSymbol, finalStateSet, transitions, numberOfTapes);
  }

  /**
   * @brief Read next non-empty line or throw error.
   *
   * Helper method to read lines that must be present in the file.
   *
   * @param errorMessage message for error if line missing/empty
   * @param br reader to read from
   * @return the line read
   * @throws IllegalArgumentException if line missing or empty
   * @throws IOException if read error occurs
   */
  private static String checkMandatoryLine(String errorMessage, BufferedReader br) throws IllegalArgumentException, IOException {
    String line;
    if ((line = br.readLine()) == null || line.trim().length() == 0) {
      br.close();
      throw new IllegalArgumentException(errorMessage);
    }
    return line;
  }

  /**
   * @brief Validate machine components and construct instance.
   *
   * Checks all constraints on the machine definition:
   * - Input alphabet ⊆ tape alphabet
   * - Initial state ∈ states
   * - Blank symbol ∈ tape alphabet - input alphabet
   * - Final states ⊆ states
   * - At least one tape
   * - Valid transitions
   * - No duplicate transitions
   *
   * @param stateSet set of all states
   * @param inputAlphabet input alphabet
   * @param tapeAlphabet tape alphabet
   * @param initialState initial state
   * @param blankSymbol blank symbol
   * @param finalStateSet set of final states
   * @param transitions list of transitions
   * @param numberOfTapes number of tapes
   * @return validated Turing machine instance
   * @throws IllegalArgumentException if any constraint violated
   */
  private static MultiTapeTuringMachine checkValidMachine(StateSet stateSet, Alphabet inputAlphabet, Alphabet tapeAlphabet, State initialState, Symbol blankSymbol, StateSet finalStateSet, List<Transition> transitions, int numberOfTapes) {
    if (!tapeAlphabet.containsAll(inputAlphabet))
      throw new IllegalArgumentException("input alphabet is not a subset of tape alphabet");
    if (!stateSet.contains(initialState))
      throw new IllegalArgumentException("initial state does not belong to state set");
    if (inputAlphabet.contains(blankSymbol))
      throw new IllegalArgumentException("input alphabet can not contain blank symbol");
    if (!tapeAlphabet.contains(blankSymbol))
      throw new IllegalArgumentException("blank symbol does not belong to tape alphabet");
    if (!stateSet.containsAll(finalStateSet))
      throw new IllegalArgumentException("final state set must be a subset of state set");
    if (numberOfTapes <= 0)
      throw new IllegalArgumentException("turing machine must have at least one tape");
    Map<TransitionKey, TransitionValue> transitionMap = new HashMap<TransitionKey, TransitionValue>();
    for (Transition transition : transitions) {
      checkValidTransition(stateSet, tapeAlphabet, transition);
      TransitionKey key = transition.getKey();
      if (transitionMap.get(key) != null)
        throw new IllegalArgumentException("duplicated transition key");
      TransitionValue value = transition.getValue();
      transitionMap.put(key, value);
    }
    return new MultiTapeTuringMachine(stateSet, inputAlphabet, tapeAlphabet, initialState, blankSymbol, finalStateSet, transitionMap, numberOfTapes);
  }

  /**
   * @brief Validate a single transition rule.
   *
   * Checks that:
   * - States in key and value exist in state set
   * - All symbols in key and value belong to tape alphabet
   *
   * @param stateSet set of valid states
   * @param tapeAlphabet set of valid tape symbols
   * @param transition transition to validate
   * @throws IllegalArgumentException if transition is invalid
   */
  private static void checkValidTransition(StateSet stateSet, Alphabet tapeAlphabet, Transition transition) {
    TransitionKey key = transition.getKey();
    TransitionValue value = transition.getValue();
    if (!stateSet.contains(key.getState()))
      throw new IllegalArgumentException("state in transition does not belongs to state set");
    if (!tapeAlphabet.containsAll(Arrays.asList(key.getInputSymbols())))
      throw new IllegalArgumentException("tape symbol in transition does not belongs to tape alphabet");
    if (!stateSet.contains(value.getState()))
      throw new IllegalArgumentException("state in transition does not belongs to state set");
    for (WriteMove writeMove : value.getWriteMoves())
      if (!tapeAlphabet.contains(writeMove.getOutputSymbol()))
        throw new IllegalArgumentException("tape symbol in transition does not belongs to tape alphabet");
  }

}