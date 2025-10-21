package turing.machine.core;

import java.util.Map;

import turing.machine.components.Alphabet;
import turing.machine.components.MultiTape;
import turing.machine.components.StateSet;
import turing.machine.components.Symbol;
import turing.machine.components.Transition;
import turing.machine.components.TransitionKey;
import turing.machine.components.TransitionValue;
import turing.machine.components.State;

/**
 * @brief Core implementation of a multi-tape Turing machine.
 *
 * This class implements a deterministic Turing machine with multiple tapes.
 * The machine is defined by:
 * - Q: A finite set of states
 * - Σ: Input alphabet (symbols allowed in input strings)
 * - Γ: Tape alphabet (all symbols that can appear on tapes)
 * - s: Initial state
 * - b: Blank symbol
 * - F: Set of final (accepting) states
 * - δ: Transition function mapping (state, symbols) to (state, write/moves)
 *
 * The first tape contains the input initially; all other tapes start empty.
 * The machine accepts an input if it reaches a final state.
 */
public class MultiTapeTuringMachine {

  private final StateSet stateSet;
  private final Alphabet inputAlphabet;
  private final Alphabet tapeAlphabet;
  private final State initialState;
  private final Symbol blankSymbol;
  private final StateSet finalStateSet;
  private final Map<TransitionKey, TransitionValue> transitionMap;
  private final int numberOfTapes;
  private MultiTape tapes;

  /**
   * @brief Construct a multi-tape Turing machine with all components.
   *
   * @param stateSet set of all machine states (Q)
   * @param inpuAlphabet allowed input symbols (Σ)
   * @param tapeAlphabet all symbols usable on tapes (Γ)
   * @param initialState starting state (s)
   * @param blankSymbol symbol for empty cells (b)
   * @param finalStateSet accepting states (F)
   * @param transitionMap transition function (δ)
   * @param numberOfTapes number of parallel tapes (≥1)
   */
  public MultiTapeTuringMachine(StateSet stateSet, Alphabet inpuAlphabet, Alphabet tapeAlphabet, State initialState, Symbol blankSymbol, StateSet finalStateSet, Map<TransitionKey, TransitionValue> transitionMap, int numberOfTapes) {
    this.stateSet = stateSet;
    this.inputAlphabet = inpuAlphabet;
    this.tapeAlphabet = tapeAlphabet;
    this.initialState = initialState;
    this.blankSymbol = blankSymbol;
    this.finalStateSet = finalStateSet;
    this.transitionMap = transitionMap;
    this.numberOfTapes = numberOfTapes;
  }

  /**
   * @brief Access the machine's tapes.
   *
   * @return current tape configuration or null if no input processed yet
   */
  public MultiTape getTapes() {
    return tapes;
  }

  /**
   * @brief Process an input string and determine if it's accepted.
   *
   * Initializes tapes with the input string on tape 0 and runs the machine
   * until it halts. The input is accepted if the machine halts in a final
   * state.
   *
   * @param inputString string to process (must use input alphabet)
   * @return true if input is accepted, false if rejected
   */
  public boolean run(String inputString) {
    tapes = new MultiTape(inputString.trim(), blankSymbol, numberOfTapes);
    return execute(initialState);
  }

  /**
   * @brief Format machine definition as a human-readable string.
   *
   * Shows all components of the machine:
   * - Q (states)
   * - Σ (input alphabet)
   * - Γ (tape alphabet)
   * - s (initial state)
   * - b (blank symbol)
   * - F (final states)
   * - Number of tapes
   * - δ (all transitions)
   *
   * @return formatted string representation
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Q = ").append(stateSet).append('\n');
    sb.append("Σ = ").append(inputAlphabet).append('\n');
    sb.append("Γ = ").append(tapeAlphabet).append('\n');
    sb.append("s = ").append(initialState.getStateId()).append('\n');
    sb.append("b = ").append(blankSymbol).append('\n');
    sb.append("F = ").append(finalStateSet).append('\n');
    sb.append("Tapes = ").append(numberOfTapes).append('\n');
    sb.append("δ:").append('\n');
    int totalTransitions = transitionMap.values().size();
    int transitionCounter = 0;
    for (Map.Entry<TransitionKey, TransitionValue> entry : transitionMap.entrySet()) {
      sb.append(new Transition(entry.getKey(), entry.getValue()));
      if (transitionCounter < totalTransitions - 1) sb.append('\n');
      ++transitionCounter;
    }
    return sb.toString();
  }

  /**
   * @brief Core execution loop starting from given state.
   *
   * Repeatedly looks up and applies transitions until no transition applies.
   * A transition applies when current state and tape symbols match its key.
   *
   * @param currentState state to start execution from
   * @return true if halted in final state, false otherwise
   */
  private boolean execute(State currentState) {
    TransitionValue transition;
    while ((transition = transitionMap.get(new TransitionKey(currentState, tapes.readAll()))) != null) {
      tapes.updateAll(transition.getWriteMoves());
      currentState = transition.getState();
    }
    if (finalStateSet.contains(currentState))
      return true;
    return false;
    }

}
