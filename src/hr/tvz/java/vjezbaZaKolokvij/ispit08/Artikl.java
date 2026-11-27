package hr.tvz.java.vjezbaZaKolokvij.ispit08;

import javax.sound.sampled.Port;

public class Artikl implements Proizvod, Comparable<Artikl> {
    private String sifra;
    private double cijena;
    private int kolicina:

    public Artikl(String sifra, double cijena, int kolicina){
        this.sifra = sifra;
        this.cijena = cijena;
        this.kolicina = kolicina;
    }

    public void setKolicina(int kolicina){
        this.kolicina = kolicina;
    }

    @Override
    public String getSifra() {return sifra;}

    @Override
    public double getCijena() {return cijena;}

    public int getKolicina() {return kolicina;}

    @Override
    public int compareTo(Artikl drugi){
        return Double.compare(this.cijena,drugi.getCijena());
    }


}
