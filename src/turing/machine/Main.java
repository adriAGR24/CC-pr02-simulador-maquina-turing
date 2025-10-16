package turing.machine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import turing.machine.core.MultiTapeTuringMachine;
import turing.machine.io.ReadMultiTapeTuringMachine;

public class Main {
  public static void main(String[] args) {
    try {
      //ArgumentsParser parser = new ArgumentsParser(args);
      //StackAutomaton stackAutomaton = ReadStackAutomaton.readFileAutomaton(parser.automatonFileRoute);
      //List<String> stringsToCheck = ReadStringFile.readPerSpace(parser.stringsFileRoute);
      //StackAutomatonSimulator simulator = new StackAutomatonSimulator(stackAutomaton, stringsToCheck);
      //simulator.run(parser.trace);
      MultiTapeTuringMachine machine = ReadMultiTapeTuringMachine.readFile("turing-machines-examples/example1.txt");
      System.out.println(machine);
    } catch (Exception error) {
      System.err.println("ERROR: " + error.getMessage());
      System.exit(1);
    }
  }
}