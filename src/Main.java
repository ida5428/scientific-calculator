import utils.*;
import static utils.Formatting.*;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

   public static void main(String[] args) {
      printHelp(args);
      ArrayList<String> variables = new ArrayList<>();
      ArrayList<Double> values = new ArrayList<>();

      Lexer lexer = new Lexer();
      Scanner sc = new Scanner(System.in);

      int lineCount = 0;
      boolean isRunning = true;

      while (isRunning) {
         print(GREEN, " > ");
         String input = sc.nextLine().toLowerCase().trim();
         lineCount++;

         switch (input) {
            case "quit", "exit", "close", "q" -> {
               isRunning = false;
               continue;
            }
            case "clear", "reset" -> {
               clearLine(lineCount);
               lineCount = 0;
               continue;
            }
            case "vars", "variables" -> {
               if (variables.size() != values.size()) {
                  error("Major error with variables. Removing all variables.\n");
                  variables.clear();
                  values.clear();
                  continue;
               }

               if (variables.size() == 0) {
                  error("No variables stored.\n");
                  continue;
               }

               for (int i = 0; i < variables.size(); i++) {
                  System.out.println(colour(YELLOW, variables.get(i)) + " = " + colour(CYAN, values.get(i) + ""));
                  lineCount++;
               }

               continue;
            }
            case "" -> {
               clearLine();
               continue;
            }
         }

         List<Token> tokens = lexer.tokenise(input);

         cursorUp();
         cursorRight(input.length() + 6);

         for (Token token : tokens) {
            print(MAGENTA, token.getValue());
            print(CYAN, " | ");
         }

         // lineCount++;
         print(RESET, "\n");
      }
      sc.close();

      print(YELLOW, "Shutting down calculator...\n");
      print(BLUE, "Thank you for trying!\n");
   }

   public static void printHelp(String[] args) {
      boolean canPrintHelp = false;

      for (String arg : args) {
         if (arg.equals("--help")) {
            canPrintHelp = true;
            break;
         }
      }

      if (canPrintHelp) {
         print(GREEN, "help");
         System.out.println();
      }
   }

   public static boolean equalsAny(String value, String... options) {
      for (String option : options) {
         if (option.equals(value)) {
            return true;
         }
      }
      return false;
   }
}
