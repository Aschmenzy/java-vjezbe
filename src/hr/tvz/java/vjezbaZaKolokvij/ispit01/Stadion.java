package hr.tvz.java.vjezbaZaKolokvij.ispit01;

import java.util.List;
import java.util.Objects;

public class Stadion {
    private String naziv;
    private int kapacitet;

    public Stadion(String naziv, int kapacitet){
        this.naziv = naziv;
        setKapacitet(kapacitet);
    }

    void setNaziv(String naziv){
        this.naziv = naziv;
    }

    String getNaziv(){
        return naziv;
    }

    void setKapacitet(int kapacitet){
        if (kapacitet < 0){
            throw new IllegalArgumentException("Kapacitet ne smije biti negativan");
        }
        this.kapacitet = kapacitet;
    }

    int getKapacitet(){
        return kapacitet;
    }

    @Override
    public String toString(){
        return "Stadion " + naziv + " (" + kapacitet + ")";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || o.getClass() != getClass()) return false;
        Stadion stadion = (Stadion) o;
        return Objects.equals(naziv, stadion.naziv);
    }

    @Override
    public int hashCode(){
        return Objects.hash(naziv);
    }

    public static Stadion najveci(List<Stadion> stadioni){
        if(stadioni.isEmpty() || stadioni == null){
            return null;
        }

        Stadion max = stadioni.get(0);
        for (Stadion s : stadioni){
            if(max.getKapacitet() < s.getKapacitet()){
                max = s;
            }
        }
        return max;
    }


}
