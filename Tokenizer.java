import java.util.*;
import java.nio.file.*;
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
    "usann", TokenType.USANN,
    "eller", TokenType.ELLER,
    "og", TokenType.OG
    );
    String kilde;
    

    
    void les (String tekst){
        kilde = tekst;
        while (posisjon < tekst.length()){
            char tegn = characterAt(posisjon);
            if (tegn == '\n'){
                linjeteller++;
                posisjon++;
            }
            else if (Character.isWhitespace(tegn)) {
                posisjon++;
            } 
            else if (Character.isLetter(tegn)){
                String ord = "";
                int start = posisjon;
                while (Character.isLetterOrDigit(tegn)){
                    ord += tegn;
                    posisjon += 1;
                    tegn = characterAt(posisjon);
                }
                ord = ord.toLowerCase();
                TokenType type = nokkelord.getOrDefault(ord, TokenType.NAVN);
                tokens.add(new Token(type, ord, null, linjeteller));
            }
            else if (Character.isDigit(tegn)){
                String tall = "";
                while (Character.isDigit(tegn)){
                    tall += tegn;
                    posisjon++;
                    tegn = characterAt(posisjon);
                }
                tokens.add(new Token(TokenType.TALL, tall, Double.parseDouble(tall), linjeteller));
            }
            else if (characterAt(posisjon) == '='){
                if (characterAt(posisjon+1) == '='){
                    tokens.add(new Token(TokenType.LIKLIK, "==", null, linjeteller));
                    posisjon += 2;
                }
                else{
                    tokens.add(new Token(TokenType.LIK, "=", null, linjeteller));
                    posisjon += 2;
                }
                
                
            }
            else if (characterAt(posisjon) == '+' && characterAt(posisjon+1) == '+'){
                tokens.add(new Token(TokenType.INKREMENT, "++", null, linjeteller));
                posisjon += 2;
            }
            else if (characterAt(posisjon) == '-' && characterAt(posisjon+1) == '-'){
                tokens.add(new Token(TokenType.DEKREMENT, "--", null, linjeteller));
                posisjon++;
            }
            else{
                tokens.add(lagToken(tegn));
                posisjon++;
            }
            
                
        }
        tokens.add(new Token(TokenType.SLUTT, "", null, linjeteller));
    }

    
    char characterAt(int pos) {
        if (pos >= kilde.length()) return '\0';
            return kilde.charAt(pos);
    }
    Token lagToken(char tegn){
        return switch(tegn){
            case '+' -> new Token(TokenType.PLUSS, String.valueOf(tegn), null, linjeteller);
            case '-' -> new Token(TokenType.MINUS, String.valueOf(tegn), null, linjeteller);
            case '<' -> new Token(TokenType.LT, String.valueOf(tegn), null, linjeteller);
            case '>' -> new Token(TokenType.GT, String.valueOf(tegn), null, linjeteller);
            case ',' -> new Token(TokenType.KOMMA, String.valueOf(tegn), null, linjeteller);
            case '*' -> new Token(TokenType.GANGE, String.valueOf(tegn), null, linjeteller);
            case '/' -> new Token(TokenType.DELE, String.valueOf(tegn), null, linjeteller);
            case '(' -> new Token(TokenType.V_PARENTES, String.valueOf(tegn), null, linjeteller);
            case ')' -> new Token(TokenType.H_PARENTES, String.valueOf(tegn), null, linjeteller);
            case '{' -> new Token(TokenType.V_KROLL, String.valueOf(tegn), null, linjeteller);
            case '}' -> new Token(TokenType.H_KROLL, String.valueOf(tegn), null, linjeteller);            
            case '!' -> new Token(TokenType.IKKE, String.valueOf(tegn), null, linjeteller);            
            default -> throw new RuntimeException("Ukjent tegn: " + tegn);
        };
    }
    public static void main(String[] args) throws Exception{
        Tokenizer t = new Tokenizer();
        String kode = Files.readString(Path.of("eksempel.txt"));
        t.les(kode);

        for (Token tok : t.tokens) {
            System.out.println(tok);
        }
    }
    
}

