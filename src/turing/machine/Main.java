package turing.machine;

import java.util.List;

import turing.machine.core.MultiTapeTuringMachine;
import turing.machine.io.ReadMultiTapeTuringMachine;
import turing.machine.io.ReadStringFile;
import turing.machine.simulation.TuringMachineSimulator;
import turing.machine.utils.ArgumentParser;

public class Main {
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