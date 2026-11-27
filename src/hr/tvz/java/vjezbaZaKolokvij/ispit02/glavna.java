package hr.tvz.java.vjezbaZaKolokvij.ispit02;

import java.util.ArrayList;
import java.util.List;

public class glavna {
    public static void main(String[] args) {
        List<Placanje> placanja = new ArrayList<>();

        try {
            placanja.add(new Clanarina("Ana", 30, 12));
            placanja.add(new Clanarina("Ivan", 25, 2));
            placanja.add(new Clanarina("Marko", -20, 6));
        } catch (NeispravanIznosException e) {
            System.out.println(e.getMessage() + ", vrijednost: " + e.getNeispravnaVrijednost());
        } finally {
            System.out.println("Kraj unosa.");
        }
        double ukupno = 0;
        for (Placanje p : placanja) {
            ukupno += p.izracunajIznos();
        }
        System.out.println("Ukupno: " + ukupno);
    }
}
