package hr.tvz.java.vjezbaZaKolokvij.ispit06;

import java.util.ArrayList;
import java.util.List;

public class Klub {
    private List<Osoba> clanovi;

    void dodaj(Osoba o){
        clanovi.add(o);
    }

    public List<Trener> treneri(){
        List<Trener> rez = new ArrayList<>();
        for (Osoba o : clanovi){
            if(o instanceof Trener t) rez.add(t);
        }
        return rez;
    }

    public int ukupnoIskustva(){
        int iskustvo = 0;
        for (Osoba o : clanovi){
            if (o instanceof Trener t) iskustvo += t.getGodineIskustva();
        }
        return iskustvo;
    }
}
