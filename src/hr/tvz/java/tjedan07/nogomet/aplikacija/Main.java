package hr.tvz.java.tjedan07.nogomet.aplikacija;

import hr.tvz.java.tjedan07.nogomet.apstraktne.Gradjevina;
import hr.tvz.java.tjedan07.nogomet.apstraktne.Osoba;
import hr.tvz.java.tjedan07.nogomet.genericki.KlupskaEvidencija;
import hr.tvz.java.tjedan07.nogomet.iznimke.KlubNijePronadenException;
import hr.tvz.java.tjedan07.nogomet.klase.*;
import hr.tvz.java.tjedan07.nogomet.pomocne.ExceptionHandler;
import hr.tvz.java.tjedan07.nogomet.zapisi.Adresa;

import java.time.Year;
import java.util.*;

public class Main {
    private static final int TRENUTNA_GODINA = Year.now().getValue();
    private static final int BEZ_GORNJE_GRANICE = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            ExceptionHandler handler = new ExceptionHandler(sc);

            int brojKlubova = handler.unesiCijeliBroj("Koliko klubova želite unijeti: ", 1, BEZ_GORNJE_GRANICE);
            Map<String, NogometniKlub> kluboviPoNazivu = new HashMap<>();

            for (int i = 0; i < brojKlubova; i++) {
                System.out.println("\n===== UNOS KLUBA " + (i + 1) + " =====");

                String naziv = handler.unesiObavezanTekst("Naziv kluba: ");
                String kljuc = normalizirajNaziv(naziv);

                while(kluboviPoNazivu.containsKey(kljuc)){
                    System.out.println("Klub s nazivom '" + naziv + "' već postoji. Unesite drugi naziv.");
                    naziv = handler.unesiObavezanTekst("Naziv kluba: ");
                    kljuc = normalizirajNaziv(naziv);
                }

                String grad = handler.unesiObavezanTekst("Grad: ");
                int godinaOsnivanja = handler.unesiCijeliBroj("Godina osnivanja: ", 1, TRENUTNA_GODINA);
                System.out.println();

                Trener trener = unesiTrenera(handler);

                List<Igrac> igraci = unesiViseIgraca(handler);

                KlupskaEvidencija<Navijac> navijaci = unesiViseNavijaca(handler);

                List<Gradjevina> gradjevine = unesiViseGradjevina(handler);

                NogometniKlub klub = new NogometniKlub(naziv, grad, godinaOsnivanja, gradjevine, trener, igraci, navijaci);
                kluboviPoNazivu.put(kljuc,klub);
            }

            int odabir;
            do {
                System.out.println("\n===== NOGOMETNI KLUBOVI =====");
                System.out.println("1 - Pretraži klub");
                System.out.println("2 - Ispiši gradove klubova");
                System.out.println("3 - Ispiši sve klubove");
                System.out.println("0 - Završi program");
                odabir = handler.unesiOdabir("Odabir: ", 0, 3);

                switch (odabir) {
                    case 1 -> {
                        try {
                            NogometniKlub pronadeni = pronadiKlub(kluboviPoNazivu,handler.unesiObavezanTekst("Unesite naziv kluba: "));
                            System.out.println(pronadeni.getOpis());
                            ispisiBrojElemenata(pronadeni.getNavijaci());
                            ispisiImenaOsoba(pronadeni.getNavijaci());
                        } catch (KlubNijePronadenException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 2 -> {
                        ispisiGradoveKlubova(kluboviPoNazivu);
                    }
                    case 3 -> {
                        ispisiSveKlubove(kluboviPoNazivu);
                    }
                    case 0 -> {

                    }
                }
            } while (odabir != 0);

        } finally {
            sc.close();
            System.out.println("Program je završio.");
        }


    }

    //pomocne metode u mainu
    private static String normalizirajNaziv(String naziv){
        return naziv.trim().toLowerCase(Locale.ROOT);
    }

    private static NogometniKlub pronadiKlub(Map<String, NogometniKlub> kluboviPoNazivu, String naziv) throws KlubNijePronadenException {
        NogometniKlub klub = kluboviPoNazivu.get(normalizirajNaziv(naziv));

        if (klub == null) {
            throw new KlubNijePronadenException(naziv);
        }
        return klub;
    }

    private static Trener unesiTrenera(ExceptionHandler handler) {
        String imeTrenera = handler.unesiObavezanTekst("Ime trenera: ");
        String prezimeTrenera = handler.unesiObavezanTekst("Prezime trenera: ");
        int godinaRodenja = handler.unesiCijeliBroj("Godina rođenja: ", 1, TRENUTNA_GODINA);
        int godineIskustva = handler.unesiCijeliBroj("Godine iskustva: ", 0, TRENUTNA_GODINA - godinaRodenja);

        return new Trener(imeTrenera, prezimeTrenera, godinaRodenja, godineIskustva);
    }

    private static Igrac unesiJednogIgraca(ExceptionHandler handler) {
        return new Igrac(
                handler.unesiObavezanTekst("Ime: "),
                handler.unesiObavezanTekst("Prezime: "),
                handler.unesiCijeliBroj("Godina rođenja: ", 1, TRENUTNA_GODINA),
                handler.unesiCijeliBroj("Broj dresa: ", 1, 99),
                handler.unesiPoziciju("Pozicija (1 - VRATAR, 2 - BRANIC, 3 - VEZNJAK, 4 - NAPADAC): "));
    }

    private static List<Igrac> unesiViseIgraca(ExceptionHandler handler) {
        int brojIgraca = handler.unesiCijeliBroj("\nKoliko igrača želite unijeti: ", 0, BEZ_GORNJE_GRANICE);
        List<Igrac>igraci = new ArrayList<>();

        for (int i = 0; i < brojIgraca; i++) {
            System.out.println("\n--- IGRAČ " + (i + 1) + " ---");
            igraci.add(unesiJednogIgraca(handler));
        }
        return igraci;
    }

    private static Navijac unesiJednogNavijaca(ExceptionHandler handler) {
        return new Navijac(
                handler.unesiObavezanTekst("Ime: "),
                handler.unesiObavezanTekst("Prezime: "),
                handler.unesiCijeliBroj("Godina rođenja: ", 1, TRENUTNA_GODINA),
                handler.unesiCijeliBroj("Broj posjećenih utakmica: ", 0, BEZ_GORNJE_GRANICE),
                handler.unesiCijeliBroj("Glasnoća navijanja (1-10): ", 1, 10));
    }

    private static KlupskaEvidencija<Navijac> unesiViseNavijaca(ExceptionHandler handler) {
        int brojNavijaca = handler.unesiCijeliBroj("\nKoliko navijača želite unijeti: ", 0, BEZ_GORNJE_GRANICE);
        KlupskaEvidencija<Navijac> navijaci = new KlupskaEvidencija<>();

        for (int i = 0; i < brojNavijaca; i++) {
            System.out.println("\n--- NAVIJAČ " + (i + 1) + " ---");
            navijaci.dodaj(unesiJednogNavijaca(handler));
        }
        return navijaci;
    }

    private static Gradjevina unesiJednuGradjevinu(ExceptionHandler handler) {
        int vrstaGradevine = handler.unesiOdabir("Vrsta (1 - Stadion, 2 - MedicinskaOrdinacija, 3 - SportskiDom): ", 1, 3);
        String nazivGradjevine = handler.unesiObavezanTekst("Naziv: ");
        Adresa adresaGradjevine = new Adresa(
                handler.unesiObavezanTekst("Ulica: "),
                handler.unesiObavezanTekst("Kućni broj: "),
                handler.unesiObavezanTekst("Grad: "));

        return switch (vrstaGradevine) {
            case 1 -> new Stadion(
                    adresaGradjevine,
                    nazivGradjevine,
                    handler.unesiOpcionalniCijeliBroj("Kapacitet: ", 1, BEZ_GORNJE_GRANICE),
                    handler.unesiOpcionalniCijeliBroj("Godina izgradnje: ", 1, TRENUTNA_GODINA),
                    handler.unesiOpcionalniBoolean("Natkriven (true/false): "));
            case 2 -> new MedicinskaOrdinacija(
                    adresaGradjevine,
                    nazivGradjevine,
                    handler.unesiCijeliBroj("Broj ambulanti: ", 1, BEZ_GORNJE_GRANICE),
                    handler.unesiBoolean("Ima hitnu službu (true/false): "));
            case 3 -> new SportskiDom(
                    adresaGradjevine,
                    nazivGradjevine,
                    handler.unesiCijeliBroj("Broj kreveta: ", 1, BEZ_GORNJE_GRANICE),
                    handler.unesiBoolean("Ima blagovaonicu (true/false): "));
            default -> throw new IllegalStateException("Nepoznata vrsta građevine: " + vrstaGradevine);
        };
    }

    private static List<Gradjevina> unesiViseGradjevina(ExceptionHandler handler) {
        int brojGradevina = handler.unesiCijeliBroj("\nKoliko građevina želite unijeti: ", 0, BEZ_GORNJE_GRANICE);
        List<Gradjevina> gradjevine = new ArrayList<>();
        for (int i = 0; i < brojGradevina; i++) {
            System.out.println("\n--- GRAĐEVINA " + (i + 1) + " ---");
            gradjevine.add(unesiJednuGradjevinu(handler));

        }
        return gradjevine;
    }

    private static void ispisiBrojElemenata(KlupskaEvidencija<?> evidencija) {
        System.out.println("Broj navijača: " + evidencija.brojElemenata());
    }

    private static void ispisiImenaOsoba(KlupskaEvidencija<? extends Osoba> evidencija) {
        System.out.println("Popis imena navijača:");

        if (evidencija.jePrazna()) {
            System.out.println("Nema unesenih osoba.");
            return;
        }

        for (int i = 0; i < evidencija.brojElemenata(); i++) {
            Osoba osoba = evidencija.dohvati(i);
            System.out.println(osoba.getIme() + " " + osoba.getPrezime());
        }
    }

    private static void ispisiGradoveKlubova(Map<String, NogometniKlub> kluboviPoNazivu){
        Set<String> gradoviKlubova = new HashSet<>();

        kluboviPoNazivu.values().forEach(nk -> gradoviKlubova.add(nk.getGrad()));

        System.out.println("Gradovi klubova:");

        if (gradoviKlubova.isEmpty()) {
            System.out.println("Nema unesenih gradova.");
            return;
        }

        gradoviKlubova.forEach(grad -> System.out.println(grad));
    }

    private static void ispisiSveKlubove(Map<String, NogometniKlub> kluboviPoNazivu){
        System.out.println("Popis nogometnih klubova:");

        kluboviPoNazivu.forEach((kljuc,klub) ->
                System.out.println(klub.getNaziv() + " - " + klub.getGrad()));
    }
}


