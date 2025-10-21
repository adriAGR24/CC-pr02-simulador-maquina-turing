package turing.machine.components;

/**
 * @brief Represents a single transition rule in a multi-tape Turing machine.
 *
 * A transition pairs a condition ({@link TransitionKey} containing current state
 * and symbols read) with an action ({@link TransitionValue} containing new state
 * and write/move operations). Together these define one row in the machine's
 * transition function δ.
 */
public class Transition {

  private final TransitionKey key;
  private final TransitionValue value;

  /**
   * @brief Create a transition with given key and value parts.
   *
   * @param key condition that triggers this transition
   * @param value actions to perform when transition occurs
   */
  public Transition(TransitionKey key, TransitionValue value) {
    this.key = key;
    this.value = value;
  }

  /**
   * @brief Get the condition part of this transition.
   *
   * @return transition key (current state and symbols)
   */
  public TransitionKey getKey() {
    return key;
  }

  /**
   * @brief Get the action part of this transition.
   *
   * @return transition value (new state and write/move operations)
   */
  public TransitionValue getValue() {
    return value;
  }

  /**
   * @brief Format transition as a string in the form "key = value".
   *
   * @return string representation of the transition
   */
  @Override
  public String toString() {
    return this.key + " = " + this.value;
  }

}
