package turing.machine.simulation;

import java.util.List;

import turing.machine.core.MultiTapeTuringMachine;

/**
 * @brief Simulator class for executing a Multi-tape Turing Machine with input strings.
 * 
 * This class encapsulates the simulation of a Multi-tape Turing Machine, managing
 * the execution of the machine with multiple input strings and providing formatted output
 * of the results.
 */
public class TuringMachineSimulator {
  /** The Multi-tape Turing Machine to simulate */
  private final MultiTapeTuringMachine machine;
  /** The list of input strings to process */
  private final List<String> inputStrings;

  /**
   * @brief Constructs a new Turing Machine simulator.
   * 
   * @param machine The Multi-tape Turing Machine to simulate
   * @param inputStrings List of input strings to process through the machine
   */
  public TuringMachineSimulator(MultiTapeTuringMachine machine, List<String> inputStrings) {
    this.machine = machine;
    this.inputStrings = inputStrings;
  }

  /**
   * @brief Runs the simulation and prints the results.
   * 
   * Executes the simulation of the Turing Machine with all input strings and
   * displays the machine definition and computation results in a formatted manner.
   */
  public void run() {
    System.out.println("\u001b[1m\u001b[4mTuring Machine Definition\u001b[0m");
    System.out.println();
    System.out.println(machine + "\n\n");
    System.out.println("\u001b[1m\u001b[4mString Computation\u001b[0m");
    System.out.println();
    System.out.println(computeStrings());
  }

  /**
   * @brief Processes all input strings through the Turing Machine.
   * 
   * Runs each input string through the Turing Machine and generates a formatted
   * string containing the results, including whether each string was accepted
   * and the final state of the tapes.
   * 
   * @return A formatted string containing the computation results for all input strings
   */
  public String computeStrings() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < inputStrings.size(); ++i) {
      String inputString = inputStrings.get(i);
      boolean accepted = machine.run(inputString);
      sb.append("String '" + inputString + "' accepted: " + accepted).append("\n\n");
      sb.append(machine.getTapes());
      if (i < inputStrings.size() - 1) sb.append("\n\n\n");
    }
    return sb.toString();
  }
}
