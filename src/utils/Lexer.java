package utils;

import java.util.List;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Lexer {
   private int currentPosition = 0;

   public List<Token> tokenise(String expression) {
      currentPosition = 0;
      List<Token> tokens = new ArrayList<>();

      while (currentPosition < expression.length()) {
         char currentChar = expression.charAt(currentPosition);

         if (Character.isWhitespace(currentChar)) {
            currentPosition++;
            continue;
         }

         Token token = nextToken(expression);

         if (token != null) {
            tokens.add(token);
         } else {
            System.out.println("big fail");
            System.exit(1);
         }
      }

      return tokens;
   }

   private Token nextToken(String expression) {
      if (currentPosition >= expression.length()) {
         return null;
      }

      String[] tokenPatterns = {
         "=",                           // Equals
         "(\\d+(\\.\\d+)?|\\.\\d+)",    // Numbers
         "e|pi",                        // Constants
         "sin|cos|tan|log|ln",          // Functions
         "[a-zA-Z]+",                   // Variables
         "[+\\-*/^]",                   // Operators
         "\\(",                         // Left bracket
         "\\)",                         // Right bracket
      };

      TokenType[] tokenTypes = {
         TokenType.EQUALS,
         TokenType.NUMBER,
         TokenType.CONSTANT,
         TokenType.FUNCTION,
         TokenType.VARIABLE,
         TokenType.OPERATOR,
         TokenType.LEFT_BRACKET,
         TokenType.RIGHT_BRACKET,
      };

      for (int i = 0; i < tokenPatterns.length; i++) {
         Pattern pattern = Pattern.compile("^" + tokenPatterns[i]);
         Matcher matcher = pattern.matcher(expression.substring(currentPosition));

         if (matcher.lookingAt()) {
            String value = matcher.group();
            currentPosition += value.length();
            return new Token(tokenTypes[i], value);
         }
      }

      return null;
   }
}
