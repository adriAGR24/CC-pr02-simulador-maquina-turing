package turing.machine.components;

/**
 * @brief Represents a named state in the Turing machine's finite control.
 *
 * States are identified by a string id and implement value semantics via
 * {@link #equals(Object)} and {@link #hashCode()} to allow use in sets and maps.
 */

import java.util.Objects;

public class State {

  private final String id;

  /**
   * @brief Construct a State with the given identifier.
   *
   * @param stateId textual identifier for the state
   */
  public State(String stateId) throws IllegalArgumentException {
    this.id = stateId;
  }

  /**
   * @brief Retrieve the state's identifier.
   *
   * @return textual id of the state
   */
  public String getStateId() {
    return this.id;
  }

  /**
   * @brief String representation of the state (its id).
   *
   * @return the state id as a string
   */
  @Override
  public String toString() {
    return this.id + "";
  }

  /**
   * @brief Check if this state equals another object.
   *
   * Two states are equal if they have the same id.
   *
   * @param obj object to compare with
   * @return true if obj is a State with the same id
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    State other = (State) obj;
    return Objects.equals(this.id, other.id);
  }

  /**
   * @brief Generate a hash code for this state.
   *
   * The hash code is based on the state's id to ensure
   * equals/hashCode contract.
   *
   * @return hash code value
   */
  @Override
  public int hashCode() {
    return Objects.hash(this.id);
  }

}
