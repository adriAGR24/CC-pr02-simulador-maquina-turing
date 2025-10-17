package turing.machine.simulation;

import java.util.List;

import turing.machine.core.MultiTapeTuringMachine;

public class TuringMachineSimulator {
  private final MultiTapeTuringMachine machine;
  private final List<String> inputStrings;

  public TuringMachineSimulator(MultiTapeTuringMachine machine, List<String> inputStrings) {
    this.machine = machine;
    this.inputStrings = inputStrings;
  }

  public void run() {
    System.out.println("\u001b[1m\u001b[4mTuring Machine Definition\u001b[0m");
    System.out.println();
    System.out.println(machine + "\n\n");
    System.out.println("\u001b[1m\u001b[4mString Computation\u001b[0m");
    System.out.println();
    System.out.println(computeStrings());
  }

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
