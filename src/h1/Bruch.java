package h1;

public class Bruch {

    private int zaehler;
    private int nenner;

    // Konstruktor
    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    // (1) ggT
    private int ggT(int x, int y) {

        // sicherstellen, beide Werte positiv 
        x = Math.abs(x);
        y = Math.abs(y);

       
        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }

        return x;  // ggT
    }

    // (2) shorten – kürzt den Bruch
    public void shorten() {
        int ggt = ggT(zaehler, nenner);

        // durch den ggT teilen
        zaehler = zaehler / ggt;
        nenner = nenner / ggt;
    }

    // (3) Prüfen zwei Brüche denselben Wert 
    public boolean hasSameValueAs(Bruch b) {
        // Brüche haben den gleichen Wert, wenn a/b = c/d
        // vermeiden mit Kreuzmultiplikation
        return this.zaehler * b.nenner == this.nenner * b.zaehler;
    }

    // Für bessere Ausgabe
    @Override
    public String toString() {
        return zaehler + "/" + nenner;
    }
}
