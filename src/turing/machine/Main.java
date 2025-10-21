package turing.machine;

import java.util.List;

import turing.machine.core.MultiTapeTuringMachine;
import turing.machine.io.ReadMultiTapeTuringMachine;
import turing.machine.io.ReadStringFile;
import turing.machine.simulation.TuringMachineSimulator;
import turing.machine.utils.ArgumentParser;

/**
 * @brief Program entry point for the Multi-Tape Turing Machine simulator.
 *
 * This class parses command line arguments, reads a Turing machine definition
 * and a list of input strings, then runs the simulator printing results to
 * standard output. Any error during setup will be printed to standard error
 * and the program will exit with status 1.
 */
public class Main {
  /**
   * @brief Main method invoked by the Java runtime.
   *
   * Expected arguments are processed by {@link turing.machine.utils.ArgumentParser}.
   * The machine definition file and the file containing input strings are read
   * and the simulation is executed.
   *
   * @param args command line arguments (see runProgram.sh -h for usage)
   */
  public static void main(String[] args) {
    try {
      ArgumentParser parser = new ArgumentParser(args);
      MultiTapeTuringMachine machine = ReadMultiTapeTuringMachine.readFile(parser.machineFileRoute);
      List<String> inputStrings = ReadStringFile.readPerSpace(parser.stringsFileRoute);
      TuringMachineSimulator simulator = new TuringMachineSimulator(machine, inputStrings);
      simulator.run();
    } catch (Exception error) {
      System.err.println("ERROR: " + error.getMessage());
      System.exit(1);
    }
  }
}