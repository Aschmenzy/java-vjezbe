package hr.tvz.java.vjezbaZaKolokvij.ispit03;

public class Cvor<T> {
    T vrijednost;
    Cvor<T> lijevo;
    Cvor<T> desno;

    public Cvor(T vrijednost) {
        this.vrijednost = vrijednost;
    }
}