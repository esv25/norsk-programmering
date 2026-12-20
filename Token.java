class Token{
    TokenType type;
    String tekst;
    Object verdi;
    int linje;
    Token(TokenType type, String tekst, Object verdi, int linje){
        this.type = type;
        this.tekst = tekst;
        this.verdi = verdi;
        this.linje = linje;
    }

    @Override
    public String toString(){
        return type + " " + tekst + " = " + verdi + "(linje: " + linje +")";
    }
}