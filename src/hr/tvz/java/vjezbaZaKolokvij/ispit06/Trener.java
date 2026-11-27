package hr.tvz.java.vjezbaZaKolokvij.ispit06;

import hr.tvz.java.vjezbaZaKolokvij.ispit02.NeispravanIznosException;

public class Trener extends Osoba{
    private String licenca;
    private int godineIskustva;

    public Trener(String ime,String licenca,int godineIskustva){
        super(ime);
        this.licenca = licenca;
        setGodineIskustva(godineIskustva);
    }

   public void setLicenca(String licenca){
        this.licenca = licenca;
    }

   public void setGodineIskustva(int godineIskustva){
        if(godineIskustva < 0) throw new NeispravanIznosException("Godine ne smiju biti negativne");
        this.godineIskustva = godineIskustva;
    }

   public int getGodineIskustva(){
        return godineIskustva;
   }

   public String getLicenca(){
        return licenca;
   }

   @Override
    public String getUloga(){
        return "Trener";
   }

    @Override
    public String toString() {
        return ime + " (" + licenca + ", " + godineIskustva + " god.)";
    }
}
