package hr.tvz.java.vjezbaZaKolokvij.ispit07;

import java.util.Map;
import java.util.TreeMap;

public class Tablica {
    private Map<String, Integer> bodovi;

    void dodaj(Utakmica u){
        bodovi.putIfAbsent(u.getDomacin(), 0);
        bodovi.putIfAbsent(u.getGost(), 0);
        String p = u.pobjednik();
        if (p.equals("Neriješeno")) {
            bodovi.put(u.getDomacin(), bodovi.get(u.getDomacin()) + 1);
            bodovi.put(u.getGost(), bodovi.get(u.getGost()) + 1);
        } else {
            bodovi.put(p, bodovi.get(p) + 3);
        }
    }

    public int bodovi(String klub) throws KlubNePostojiException{
        if(!bodovi.containsKey(klub)) throw new KlubNePostojiException("Ovaj klub ne postoji");
        return bodovi.get(klub);
    }

    public void ispisi(){
        Map<String, Integer> sortirano = new TreeMap<>(bodovi);
        for (Map.Entry<String, Integer> e : sortirano.entrySet()) {
                System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
}
