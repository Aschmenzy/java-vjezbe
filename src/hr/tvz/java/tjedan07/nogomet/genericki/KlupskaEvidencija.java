package hr.tvz.java.tjedan07.nogomet.genericki;


import hr.tvz.java.tjedan07.nogomet.apstraktne.Osoba;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class KlupskaEvidencija<T extends Osoba> {
    private final List<T> elementi;


    public KlupskaEvidencija() {
        this.elementi = new ArrayList<>();
    }

    public void dodaj(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Element ne smije biti null.");
        }
        elementi.add(element);
    }

    public T dohvati(int indeks) {
        return elementi.get(indeks);
    }

    public int brojElemenata() {
        return elementi.size();
    }

    public boolean jePrazna() {
        return elementi.isEmpty();
    }

    public Stream<T> stream(){
        return elementi.stream();
    }
}
