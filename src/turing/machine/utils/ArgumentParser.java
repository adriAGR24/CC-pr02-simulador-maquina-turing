package turing.machine.utils;

public class ArgumentParser {
  
  public String machineFileRoute;
  public String stringsFileRoute;

  private final String useText =
    "How to use: ./runProgram.sh -m <machine_file> -s <strings_file>\n"
  + "Try ./runProgram.sh -h for more information.";

  private final String helpText =
    "This program is a Multi-Tape Turing Machine simulator, designed to compute over a series of strings.\n\n"
  + "Usage: ./runProgram.sh -m <machine_file> -s <strings_file>\n\n"
  + "Arguments:\n"
  + "- -m <machine_file>: The file containing the turing machine definition.\n"
  + "- -s <strings_file>: The file containing the strings to compute over.";

  public ArgumentParser(String[] args) {
    for (int i = 0; i < args.length; ++i) {
      String argument = args[i];
      if (argument.equals("-h")) {
        System.out.println(helpText);
        System.exit(0);
      }
      else if ((argument.equals("-m")) && (i + 1 < args.length)) {
        machineFileRoute = args[++i];
      }
      else if ((argument.equals("-s")) && (i + 1 < args.length)) {
        stringsFileRoute = args[++i];
      }
    }

    if (machineFileRoute == null) {
      System.out.println(useText);
      throw new IllegalArgumentException("no machine file provided");
    }
    if (stringsFileRoute == null) {
      System.out.println(useText);
      throw new IllegalArgumentException("no strings file provided");
    }
  }

}