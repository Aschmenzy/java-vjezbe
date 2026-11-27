package hr.tvz.java.vjezbaZaKolokvij.ispit02;

public interface Placanje {
    double izracunajIznos();

    default boolean jeSkupo(){
        return izracunajIznos() > 100;
    }
}
