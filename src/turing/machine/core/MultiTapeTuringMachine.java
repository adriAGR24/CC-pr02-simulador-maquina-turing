package turing.machine.core;

import java.util.Map;

import turing.machine.components.Alphabet;
import turing.machine.components.StateSet;
import turing.machine.components.Symbol;
import turing.machine.components.Transition;
import turing.machine.components.TransitionKey;
import turing.machine.components.TransitionValue;
import turing.machine.components.State;

public class MultiTapeTuringMachine {

  private final StateSet stateSet;
  private final Alphabet inputAlphabet;
  private final Alphabet tapeAlphabet;
  private final State initialState;
  private final Symbol blankSymbol;
  private final StateSet finalStateSet;
  private final Map<TransitionKey, TransitionValue> transitionMap;

  public MultiTapeTuringMachine(StateSet stateSet, Alphabet inpuAlphabet, Alphabet tapeAlphabet, State initialState, Symbol blankSymbol, StateSet finalStateSet, Map<TransitionKey, TransitionValue> transitionMap) {
    this.stateSet = stateSet;
    this.inputAlphabet = inpuAlphabet;
    this.tapeAlphabet = tapeAlphabet;
    this.initialState = initialState;
    this.blankSymbol = blankSymbol;
    this.finalStateSet = finalStateSet;
    this.transitionMap = transitionMap;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Q = ").append(stateSet).append('\n');
    sb.append("Σ = ").append(inputAlphabet).append('\n');
    sb.append("Γ = ").append(tapeAlphabet).append('\n');
    sb.append("s = ").append(initialState.getStateId()).append('\n');
    sb.append("b = ").append(blankSymbol).append('\n');
    sb.append("F = ").append(finalStateSet).append('\n');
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

}
