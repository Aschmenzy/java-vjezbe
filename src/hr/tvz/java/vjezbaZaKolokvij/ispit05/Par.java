package hr.tvz.java.vjezbaZaKolokvij.ispit05;

import java.util.List;

public class Par<K,V> {
    private final K kljuc;
    private final V vrijednost;

    public Par(K kljuc, V vrijednost){
        this.kljuc = kljuc;
        this.vrijednost = vrijednost;
    }

    public K getKljuc(){
        return kljuc;
    }

    public V getVrijednost(){
        return vrijednost;
    }

    @Override
    public String toString(){
        return "(" + kljuc + ", " + vrijednost + ")";
    }

    /**
     * Vraca najveci element liste po poretku
     *
     * @param <T> tip elementa
     * @param lista lisata u kojoj se trazi
     * @return najveci element liste
     * @throws IllegalArgumentException ako je lista null ili prazna
     */
    public static <T extends Comparable<T>> T najveci(List<T> lista){
        if(lista == null || lista.isEmpty()) throw new IllegalArgumentException("Lista ne smije biti prazna ili null");

        T max = lista.get(0);
        for (T elem : lista){
            if (elem.compareTo(max) > 0) max = elem;
        }

        return max;
    }
}
̧