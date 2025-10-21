package turing.machine.utils;

/**
 * @brief Command-line argument parser for the Turing Machine simulator.
 * 
 * This class handles the parsing of command-line arguments for the Turing Machine simulator,
 * validating the required machine and strings files, and providing help text when requested.
 * The parser supports the following options:
 * - -m: Path to the Turing Machine definition file
 * - -s: Path to the input strings file
 * - -h: Display help information
 */
public class ArgumentParser {
  
  /** Path to the file containing the Turing Machine definition */
  public String machineFileRoute;
  /** Path to the file containing the input strings to process */
  public String stringsFileRoute;

  /** Brief usage instructions displayed for invalid arguments */
  private final String useText =
    "How to use: ./runProgram.sh -m <machine_file> -s <strings_file>\n"
  + "Try ./runProgram.sh -h for more information.";

  /** Detailed help text displayed when -h option is used */
  private final String helpText =
    "This program is a Multi-Tape Turing Machine simulator, designed to compute over a series of strings.\n\n"
  + "Usage: ./runProgram.sh -m <machine_file> -s <strings_file>\n\n"
  + "Arguments:\n"
  + "- -m <machine_file>: The file containing the turing machine definition.\n"
  + "- -s <strings_file>: The file containing the strings to compute over.";

  /**
   * @brief Constructs a new argument parser and processes the command-line arguments.
   * 
   * Parses the provided command-line arguments to extract the paths to the machine
   * definition file and input strings file. Displays help text if -h option is used
   * and validates that both required files are specified.
   * 
   * @param args The command-line arguments to parse
   * @throws IllegalArgumentException if either the machine file or strings file is not specified
   */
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