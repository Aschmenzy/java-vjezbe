package hr.tvz.java.vjezbaZaKolokvij.ispit03;

public class BinarnoStablo<T extends Comparable<T>>{
    public Cvor<T> korjen;

    public void dodaj(T vrijednost){
        if(vrijednost == null){
            throw new IllegalArgumentException("Vrijenost ne moze biit null");
        }
        korjen = dodaj(korjen,vrijednost);
    }

    private Cvor<T> dodaj(Cvor<T> cvor, T vrijednost){
        if(cvor == null) return new Cvor<T>(vrijednost);

        int rez = vrijednost.compareTo(cvor.vrijednost);
        if (rez < 0) {
            cvor.lijevo = dodaj(cvor.lijevo, vrijednost);
        } else if (rez > 0) {
            cvor.desno = dodaj(cvor.desno, vrijednost);
        }
        // rez == 0: duplikat, ne dodajemo
        return cvor;
    }

    public boolean sadrzi(T vrijednost) {
        Cvor<T> trenutni = korijen;
        while (trenutni != null) {
            int rez = vrijednost.compareTo(trenutni.vrijednost);
            if (rez == 0) {
                return true;
            }
            trenutni = (rez < 0) ? trenutni.lijevo : trenutni.desno;
        }
        return false;
    }

    public void ispisiSortirano(){
        inorder(korjen);
        System.out.println();
    }

    private void inorder(Cvor<T> cvor) {
        if (cvor == null) {
            return;
        }
        inorder(cvor.lijevo);
        System.out.print(cvor.vrijednost + " ");
        inorder(cvor.desno);
    }

}
