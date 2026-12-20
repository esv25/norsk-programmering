import java.util.*;
class Tokenizer{
    int posisjon = 0;
    int linjeteller = 1;
    List<Token> tokens = new ArrayList<>();
    Map<String, TokenType> nokkelord = Map.of(
    "når", TokenType.NAAR,
    "hvis", TokenType.HVIS,
    "gi", TokenType.GI,
    "ut", TokenType.UT,
    "fun", TokenType.FUN,
    "for", TokenType.FOR,
    "sann", TokenType.SANN,
    "usann", TokenType.USANN
    );
    

    
    void les (String tekst){
        for (int i = 0; i < tekst.length(); i++){
            char tegn = tekst.charAt(i);
            
            tokens.add(lagToken(tegn))
        }
    }

    Token lagToken(char tegn){
        return switch(tegn){
            case '+' -> new Token(TokenType.PLUSS, String.valueOf(tegn), null, linjeteller);
            case '(' -> new Token(TokenType.V_PARENTES, String.valueOf(tegn), null, linjeteller);
            case ')' -> new Token(TokenType.H_PARENTES, String.valueOf(tegn), null, linjeteller);
            case '{' -> new Token(TokenType.V_KROLL, String.valueOf(tegn), null, linjeteller);
            case '}' -> new Token(TokenType.H_KROLL, String.valueOf(tegn), null, linjeteller);
            case "" -> new Token(TokenType.HVIS, tegn, null, linjeteller);
            
            default -> throw new RuntimeException("Ukjent tegn: " + tegn);
        };
    }
    public static void main(String[] args){
        Tokenizer t = new Tokenizer();
        t.les("(+)");
    }
}

