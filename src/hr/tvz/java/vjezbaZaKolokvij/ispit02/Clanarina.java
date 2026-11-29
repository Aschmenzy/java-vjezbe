package hr.tvz.java.vjezbaZaKolokvij.ispit02;

public class Clanarina implements Placanje{
    private String imeClana;
    private double mjesecniIznos;
    private int brojMIjeseci;

    /**
     * Stvara novu clanarinu
     *
     * @param imeClana      ime clana
     *@param mjesecniIznos iznos po mjesecu u eurima, mora biti veći od 0
     *@param brojMIjeseci   broj mjeseci, najmanje 1
     *@throws NeispravanIznosException ako je iznos ili broj mjeseci neispravan
     */

    public Clanarina(String imeClana, double mjesecniIznos, int brojMIjeseci) throws NeispravanIznosException{
        if(mjesecniIznos <= 0){
            throw new NeispravanIznosException("Mjesecni iznos mora biti veci od 0", mjesecniIznos);
        }
        if(brojMIjeseci < 1){
            throw new NeispravanIznosException("Broj mjeseci mora biti najmanje 1", brojMIjeseci);
        }

        this.imeClana = imeClana;
        this.mjesecniIznos = mjesecniIznos;
        this.brojMIjeseci = brojMIjeseci;
    }

    @Override
    public double izracunajIznos(){
        return mjesecniIznos * brojMIjeseci;
    }

    public String getImeClana() {
        return imeClana;
    }

    public double getMjesecniIznos() {
        return mjesecniIznos;
    }

    public int getBrojMjeseci() {
        return brojMIjeseci;
    }
}
