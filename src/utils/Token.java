package utils;

public class Token {

   private TokenType token;
   private String value;

   Token(TokenType token, String value) {
      this.token = token;
      this.value = value;
   }

   public TokenType getToken() {
      return token;
   }

   public String getValue() {
      return value;
   }

   @Override
   public String toString() {
      return "Token{token=" + token + ", value=\''" + value + "\''}";
   }
}
