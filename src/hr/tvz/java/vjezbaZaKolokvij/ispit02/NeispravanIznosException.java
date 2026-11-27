package hr.tvz.java.vjezbaZaKolokvij.ispit02;

public class NeispravanIznosException extends Exception {
    private double neispravnaVrijednost;

    public NeispravanIznosException(String message, double nesipravnaVrijednost) {
        super(message);
        this.neispravnaVrijednost = nesipravnaVrijednost;
    }

    double getNeispravnaVrijednost(){
        return neispravnaVrijednost;
    }
}
