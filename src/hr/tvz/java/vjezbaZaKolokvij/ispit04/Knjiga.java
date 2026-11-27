package hr.tvz.java.vjezbaZaKolokvij.ispit04;

import java.util.*;

public class Knjiga implements Comparable<Knjiga>{
    private String naziv, autor;
    private int godina;

    public Knjiga(String naziv, String autor, int godina){
        this.naziv = naziv;
        this.autor = autor;
        setGodina(godina);
    }

    public void setGodina(int godina){
        if(godina > 2026) throw new IllegalArgumentException("Godina ne moze biti veca od 2026");
        this.godina = godina;
    }

    public void setNaziv(String naziv){
        this.naziv = naziv;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getAutor() {
        return autor;
    }

    public int getGodina() {
        return godina;
    }

    @Override
    public int compareTo(Knjiga k){
        int rez = Integer.compare(this.godina, k.godina);

        if(rez != 0){
            return rez;
        }
        return this.naziv.compareTo(k.naziv);
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Knjiga k = (Knjiga) o;
        return Objects.equals(naziv,k.naziv) && Objects.equals(autor,k.autor);
    }

    @Override
    public int hashCode(){
        return Objects.hash(naziv,autor);
    }

    @Override
    public String toString(){
        return naziv + ", " + autor + " (" + godina + ") .";
    }

    public static Map<String, List<Knjiga>> poAutoru(List<Knjiga> knjige){
        Map<String,List<Knjiga>> mapa = new HashMap<>();
        for (Knjiga k : knjige){
            if(!mapa.containsKey(k.getAutor())){
                mapa.put(k.getAutor(), new ArrayList<>());
            }
            mapa.get(k.getAutor()).add(k);
        }
        return mapa;
    }
}
