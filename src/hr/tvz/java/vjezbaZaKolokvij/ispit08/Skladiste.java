package hr.tvz.java.vjezbaZaKolokvij.ispit08;

import java.util.HashMap;
import java.util.Map;

public class Skladiste<T extends Proizvod> {
    private Map<String, T> artikli = new HashMap<>();

    public void dodaj(T p){
        if(artikli.containsKey(p.getSifra())){
            throw new IllegalStateException("Artikl vec postoji");
        }

        artikli.put(p.getSifra(),p);
    }

    public T dohvati(String sifra) throws ArtiklNijePronadenException{
        T p = artikli.get(sifra);
        if (p == null) {
            throw new ArtiklNijePronadenException("Nema artikla: " + sifra);
        }
        return p;
    }



    public double ukupnaVrijednost() {
        double zbroj = 0;
        for (T p : artikli.values()) {
            zbroj += p.getCijena();
        }
        return zbroj;
    }

}
