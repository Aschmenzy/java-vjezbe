package hr.tvz.java.vjezbaZaKolokvij.ispit06;

public abstract class Osoba {
    protected String ime;
    public Osoba(String ime) { this.ime = ime; }
    public abstract String getUloga();
}
