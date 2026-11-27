package hr.tvz.java.vjezbaZaKolokvij.ispit07;

public class Utakmica {
    private String domacin,gost;
    private int golDomacin, golGost;

    public Utakmica(String domacin, String gost, int golDomacin, int golGost){
        if(domacin.equals(gost)) throw new IllegalArgumentException("Gost i domacin ne mogu biti isti");

        if(golDomacin < 0 || golGost < 0) throw new IllegalArgumentException("Broj golova ne moze biti negativan");

        this.domacin = domacin;
        this.gost = gost;
        this.golDomacin = golDomacin;
        this.golGost = golGost;
    }

    public String pobjednik(){
        if(golDomacin == golGost) return "Nerješeno";
        if(golDomacin > golGost) return domacin;
        return gost;
    }

    public String getDomacin() {
        return domacin;
    }

    public String getGost() {
        return gost;
    }

    public int getGolDomacin() {
        return golDomacin;
    }

    public int getGolGost() {
        return golGost;
    }
}
