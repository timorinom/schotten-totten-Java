package schotten;

public enum Couleur {
    ROUGE("\u001B[31m"),
    VERT("\u001B[32m"),
    BLEU("\u001B[34m"),
    MARRON("\u001B[33m"),
    VIOLET("\u001B[35m"),
    JAUNE("\u001B[93m");

    private final String codeANSI;

    Couleur(String codeANSI) {
        this.codeANSI = codeANSI;
    }

    public String getCodeANSI() {
        return codeANSI;
    }
    
    @Override
    public String toString() {
        return this.colorer(this.name());
    }

    public String colorer(String message) {
        return codeANSI + message + "\u001B[0m";
    }
}