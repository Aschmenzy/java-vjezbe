package hr.tvz.java.tjedan07.nogomet.klase;

import hr.tvz.java.tjedan07.nogomet.apstraktne.Gradjevina;
import hr.tvz.java.tjedan07.nogomet.enumeracije.Pozicija;
import hr.tvz.java.tjedan07.nogomet.genericki.KlupskaEvidencija;
import hr.tvz.java.tjedan07.nogomet.sucelja.Opisivo;

import java.util.ArrayList;
import java.util.List;

public class NogometniKlub implements Opisivo {
    private String naziv;
    private String grad;
    private int godinaOsnivanja;
    private List<Gradjevina> gradjevine;
    private Trener trener;
    private List<Igrac> igraci;
    private KlupskaEvidencija<Navijac> navijaci;

    public NogometniKlub(String naziv, String grad, int godinaOsnivanja, List<Gradjevina> gradjevine, Trener trener, List<Igrac> igraci, KlupskaEvidencija<Navijac> navijaci) {
        this.naziv = naziv;
        this.grad = grad;
        this.godinaOsnivanja = godinaOsnivanja;
        setGradjevine(gradjevine);
        this.trener = trener;
        setIgraci(igraci);
        setNavijaci(navijaci);
    }

    @Override
    public String getOpis() {
        String opis = "===== " + naziv.toUpperCase() + " =====\n";
        opis += "Grad: " + grad + "\n";
        opis += "Godina osnivanja: " + godinaOsnivanja + "\n";
        opis += "Trener: " + trener.getIme() + " " + trener.getPrezime() + "\n";

        opis += "\nIgrači:\n";
        StringBuilder ispisIgraca = new StringBuilder();
        int[] redniBroj = {1};

        igraci.stream()
                .sorted((prvi,drugi) -> Integer.compare(prvi.getBrojDresa(), drugi.getBrojDresa()))
                .forEach(ig -> {
                    ispisIgraca.append(redniBroj[0]++).append(". ")
                            .append(ig.getIme()).append(" ").append(ig.getPrezime()).append(", ")
                            .append(ig.getGodinaRodenja()).append("., dres ")
                            .append(ig.getBrojDresa()).append(", ")
                            .append(ig.getPozicija()).append("\n");
                });

        opis += ispisIgraca;

        opis += "Broj napadača: " + getBrojNapadaca() + "\n";

        opis += "\nNavijači:\n";
        StringBuilder ispisNavijaca = new StringBuilder();
        int[] redniBrojNavijaca = {1};

        navijaci.stream()
                .sorted( (prvi, drugi) -> Integer.compare(
                    drugi.getBrojPosjecenihUtakmica(), prvi.getBrojPosjecenihUtakmica()))
                .forEach(navijac -> {
                    ispisNavijaca.append(redniBrojNavijaca[0]++).append(". ")
                            .append(navijac.getIme()).append(" ").append(navijac.getPrezime()).append(", ")
                            .append(navijac.getGodinaRodenja()).append("., ")
                            .append(navijac.getBrojPosjecenihUtakmica()).append(" ")
                            .append(oblikPosjecenihUtakmica(navijac.getBrojPosjecenihUtakmica()))
                            .append(", glasnoća ").append(navijac.getGlasnocaNavijanja()).append("/10\n");
                });

        opis += ispisNavijaca;

        opis += "\nGrađevine:\n";
        for (int i = 0; i < gradjevine.size(); i++) {
            Gradjevina g = gradjevine.get(i);

            opis += "\n" + (i + 1) + ". " + g.getVrsta() + ": " + g.getNaziv() + "\n";
            opis += "   Adresa: " + g.getAdresa().ulica() + " " + g.getAdresa().kucniBroj()
                    + ", " + g.getAdresa().grad() + "\n";
            opis += "   " + g.getKapacitetZaIspis() + "\n";
            opis += g.getPosebniPodaci();
        }

        opis += "\nUkupan broj kreveta: " + getUkupanBrojKreveta() + "\n";
        return opis;
    }

    private String oblikPosjecenihUtakmica(int broj) {
        int zadnjaZnamenka = broj % 10;
        int zadnjeDvije = broj % 100;

        if (zadnjaZnamenka == 1 && zadnjeDvije != 11) {
            return "posjećena utakmica";
        }
        if (zadnjaZnamenka >= 2 && zadnjaZnamenka <= 4 && (zadnjeDvije < 12 || zadnjeDvije > 14)) {
            return "posjećene utakmice";
        }
        return "posjećenih utakmica";
    }

    public int getUkupanBrojKreveta() {
        return gradjevine.stream()
                .filter(g -> g instanceof SportskiDom)
                .mapToInt(g -> ((SportskiDom) g).getBrojKreveta())
                .sum();
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
    }

    public int getGodinaOsnivanja() {
        return godinaOsnivanja;
    }

    public void setGodinaOsnivanja(int godinaOsnivanja) {
        this.godinaOsnivanja = godinaOsnivanja;
    }

    public List<Gradjevina> getGradjevine() {
        return gradjevine;
    }

    public void setGradjevine(List<Gradjevina> gradjevine) {
        if (gradjevine == null){
            this.gradjevine = new ArrayList<>();
        }else{
            this.gradjevine = new ArrayList<>(gradjevine);
        }
    }

    public Trener getTrener() {
        return trener;
    }

    public void setTrener(Trener trener) {
        this.trener = trener;
    }

    public List<Igrac> getIgraci() {
        return igraci;
    }

    public void setIgraci(List<Igrac> igraci) {
        if (igraci == null){
            this.igraci = new ArrayList<>();
        }else{
            this.igraci = new ArrayList<>(igraci);
        }
    }

    public KlupskaEvidencija<Navijac> getNavijaci() {
        return navijaci;
    }

    public void setNavijaci(KlupskaEvidencija<Navijac> navijaci) {
        if (navijaci == null) {
            this.navijaci = new KlupskaEvidencija<>();
        } else {
            this.navijaci = navijaci;
        }
    }

    public long getBrojNapadaca(){
        return igraci.stream()
                .filter(ig -> ig.getPozicija() == Pozicija.NAPADAC)
                .count();
    }
}
