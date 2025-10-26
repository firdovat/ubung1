package org.example;

public class Abgeordneter {
    private String vorname;
    private String name;
    private String fraktion;

    // Konstruktor
    public Abgeordneter(String vorname, String name, String fraktion) {
        this.vorname = vorname;
        this.name = name;
        this.fraktion = fraktion;
    }

    // Getter-Methoden
    public String getFraktion() { return fraktion; }
    public String getName() { return name; }

    // toString für Visualisierung
    @Override
    public String toString() {
        return vorname + " " + name + " (" + fraktion + ")";
    }
}