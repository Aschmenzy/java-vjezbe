# Priprema za laboratorijsku vježbu 6 – Nogometni klub

## Cilj pripreme

Nadogradite **postojeću Java konzolnu aplikaciju za evidenciju nogometnih klubova** iz prethodnih laboratorijskih priprema. Izrađujete samo tražene promjene; **sve prethodne funkcionalnosti i pravila koja ovdje nisu izmijenjena i dalje vrijede**.

Naglasak je na uporabi **dinamičkih zbirki podataka (Java Collections Framework)**:

- uporaba sučelja `List` i implementacije `ArrayList` za pohranu više objekata
- uporaba sučelja `Set` i implementacije `HashSet` za pohranu jedinstvenih vrijednosti
- uporaba sučelja `Map` i implementacije `HashMap` za povezivanje ključeva i vrijednosti
- dodavanje elemenata, dohvaćanje podataka i prolazak kroz zbirke
- nastavak uporabe generičkih tipova iz prethodne pripreme

**Preduvjet:** funkcionalna aplikacija iz pete pripreme, uključujući klasu `Navijac`, generičku klasu `KlupskaEvidencija<T extends Osoba>`, klasu `ExceptionHandler` i vlastitu iznimku `KlubNijePronadenException`. Za izradu i pokretanje aplikacije koristi se **Java 25**.

**Promjena u odnosu na prethodne pripreme:** od ove pripreme **dopuštene su dinamičke zbirke i više se ne koriste obični nizovi za pohranu podataka**. Sve dosadašnje nizove u evidenciji klubova zamijenite odgovarajućim zbirkama. Standardni potpis metode `main` može ostati nepromijenjen. **Lambda izrazi i Stream API dopušteni su, ali nisu obvezni.** Sve zadatke moguće je riješiti uobičajenim `for` i `for-each` petljama, bez lambda izraza.

Za pitanja vezana uz pripremu javiti se na **mario.seider@tvz.hr**, uz **marko.tomic@tvz.hr** u CC-u.

---

## 1. Polazno stanje i novi zadatak

U petoj pripremi program omogućuje unos nogometnih klubova, trenera, igrača, navijača i građevina te pretraživanje kluba po nazivu. Navijači se već pohranjuju u generičku klasu `KlupskaEvidencija<Navijac>`, koja interno koristi `ArrayList`. Ostali podaci još se pohranjuju u običnim nizovima.

U ovoj pripremi potrebno je:

1. Zamijeniti pohranu **igrača i građevina** dinamičkim listama `List`.
2. Umjesto običnog niza klubova koristiti **mapu** `Map`, u kojoj je ključ naziv kluba, a vrijednost objekt kluba.
3. Pomoću **skupa** `Set` prikazati gradove u kojima se nalaze uneseni klubovi, bez ponavljanja istog grada.
4. Ukloniti zastarjelu metodu `izNiza` i navijače dodavati izravno u postojeću generičku evidenciju.
5. Zadržati siguran unos, postojeću pretragu, iznimke i sve prethodne ispise.

### Novi način pohrane podataka

```text
NogometniKlub
├── Trener trener
├── List<Igrac> igraci                         // IZMJENA
├── KlupskaEvidencija<Navijac> navijaci      // zadržava se evidencija
└── List<Gradjevina> gradjevine               // IZMJENA
    ├── Stadion
    ├── MedicinskaOrdinacija
    └── SportskiDom

Main
├── Map<String, NogometniKlub> kluboviPoNazivu // NOVO
└── Set<String> gradoviKlubova                 // stvara se za ispis gradova

KlupskaEvidencija<T extends Osoba>
└── List<T> elementi                           // ostaje; izNiza se uklanja
```

**Važno:** `List`, `Set` i `Map` su sučelja, dok su `ArrayList`, `HashSet` i `HashMap` njihove konkretne implementacije. Za ovu pripremu nisu potrebne dodatne klase niti složeniji algoritmi za sortiranje.

---

## 2. Organizacija projekta

Zadržite sve pakete i klase iz prethodne pripreme. Nove datoteke **nije potrebno izrađivati**. Mijenjaju se samo sljedeće postojeće datoteke:

```text
src/hr/tvz/nogomet/
├── aplikacija/
│   └── Main.java                        // IZMJENA
├── klase/
│   └── NogometniKlub.java               // IZMJENA
└── genericki/
    └── KlupskaEvidencija.java           // IZMJENA
```

Svi ostali paketi i klase (`Osoba`, `Igrac`, `Trener`, `Navijac`, građevine, `Adresa`, `Pozicija`, sučelja, `ExceptionHandler` i iznimke) ostaju u projektu.

Dodajte potrebne naredbe `import` iz paketa `java.util`. Koristite **generičke tipove**, primjerice `List<Igrac>`, a ne sirovi tip `List`.

---

## 3. Zamjena običnih nizova listama `List`

### 3.1. Izmjene u klasi `NogometniKlub`

Postojeće atribute za igrače i građevine zamijenite sljedećim atributima:

```java
private List<Igrac> igraci;
private List<Gradjevina> gradjevine;
```

**Zadaci:**

1. Prilagodite konstruktor klase `NogometniKlub` tako da prima `List<Igrac>` i `List<Gradjevina>`.
2. Prilagodite pripadajuće get/set metode kako bi koristile nove tipove podataka.
3. U metodi `getOpis()` ispišite sve igrače i građevine prolaskom kroz liste.
4. Prilagodite metodu `getUkupanBrojKreveta()` tako da prolazi kroz `List<Gradjevina>` i, kao dosad, zbraja krevete samo za objekte `SportskiDom`.
5. Zadržite `Trener trener`, `KlupskaEvidencija<Navijac> navijaci` i sve ostale postojeće podatke.

Za prolazak kroz listu možete koristiti `for-each` petlju:

```java
for (Igrac igrac : igraci) {
    // Ispisati postojeće podatke o igraču.
}
```

Za građevine i dalje koristite postojeći polimorfni ispis, uključujući poziv `getKapacitetZaIspis()` gdje je potreban. **Nemojte mijenjati hijerarhiju građevina.**

### 3.2. Izmjene unosa u klasi `Main`

Prilikom unosa pojedinog kluba kreirajte prazne liste:

```java
List<Igrac> igraci = new ArrayList<>();
List<Gradjevina> gradjevine = new ArrayList<>();
```

Za svakog unesenog igrača stvorite objekt `Igrac` i dodajte ga pozivom `igraci.add(igrac)`. Na isti način unesene stadione, medicinske ordinacije i sportske domove dodajte u listu `gradjevine`.

**Zadržite dosadašnja pitanja za broj igrača i broj građevina.** Broj može biti `0`, pa odgovarajuća lista tada ostaje prazna. Nije potrebno unaprijed zadavati njezinu veličinu.

Za provjeru broja elemenata i dohvat elementa po indeksu možete koristiti metode `size()` i `get(int indeks)`. Nije obvezno koristiti obje metode ako je prolazak kroz listu već izveden pomoću `for-each` petlje.

---

## 4. Generička evidencija navijača – uklanjanje metode `izNiza`

U petoj pripremi metoda `izNiza(...)` pretvarala je običan niz navijača u `KlupskaEvidencija<Navijac>`. Budući da se obični nizovi više ne koriste, **uklonite metodu `izNiza` iz klase `KlupskaEvidencija`**. Nije potrebno izrađivati zamjensku metodu `izListe` niti privremenu `List<Navijac>`.

**Zadržite** generičku klasu `KlupskaEvidencija<T extends Osoba>` s atributom `List<T> elementi`, konstruktorom bez parametara i postojećim metodama `dodaj`, `dohvati`, `brojElemenata` i `jePrazna`. Te dijelove klase ne mijenjajte.

U klasi `Main`, pri unosu svakog kluba, stvorite praznu evidenciju:

```java
KlupskaEvidencija<Navijac> evidencijaNavijaca =
        new KlupskaEvidencija<>();
```

Nakon unosa podataka i stvaranja **svakog pojedinog** objekta `Navijac`, odmah ga dodajte u evidenciju:

```java
// Pretpostavka: objekt navijac upravo je stvoren iz unesenih podataka.
evidencijaNavijaca.dodaj(navijac);
```

Za `0` navijača evidencija ostaje prazna, ali nije `null`. Kao i dosad, unos se provodi pomoću `ExceptionHandler`, a u klasu `NogometniKlub` predaje se gotova `KlupskaEvidencija<Navijac>`. Zadržite pomoćne metode za ispis broja i imena navijača iz pete pripreme.

---

## 5. Pohrana i pretraživanje klubova pomoću `Map`

Do sada su svi uneseni klubovi bili pohranjeni u običnom nizu. U klasi `Main` umjesto toga koristite mapu:

```java
Map<String, NogometniKlub> kluboviPoNazivu = new HashMap<>();
```

Ključ je **uvijek normalizirani naziv kluba**, a vrijednost je **objekt `NogometniKlub`**. Za pohranu, provjeru jedinstvenosti i pretraživanje primjenjuje se **isti postupak**: `trim().toLowerCase(Locale.ROOT)`. Tako su, primjerice, `Hajduk`, `HAJDUK` i ` hajduk ` isti ključ `hajduk`.

### 5.1. Dodavanje klubova u mapu

Nakon što je klub unesen i stvoren, dodajte ga u mapu:

```java
String kljuc = nazivKluba.trim().toLowerCase(Locale.ROOT);
kluboviPoNazivu.put(kljuc, klub);
```

**Pravilo jedinstvenosti naziva:** dva unesena kluba ne smiju imati isti naziv ako se zanemare velika i mala slova. Prije stvaranja kluba provjerite postoji li ključ pomoću `containsKey(kljuc)`. Ako postoji, ispišite razumljivu poruku i ponovno zatražite **samo naziv kluba**. Koristite postojeću metodu `ExceptionHandler.unesiObavezanTekst(...)` za svaki pokušaj unosa naziva.

Primjer: nazivi `Hajduk` i `HAJDUK` predstavljaju isti ključ `hajduk` i drugi unos mora se odbiti; različiti nazivi mogu se pohraniti kao različiti ključevi.

### 5.2. Pretraživanje kluba

Postojeću metodu `pronadiKlub` prilagodite novoj vrsti zbirke. Njezin potpis sada mora biti:

```java
private static NogometniKlub pronadiKlub(
        Map<String, NogometniKlub> kluboviPoNazivu, String naziv
) throws KlubNijePronadenException
```

Metoda mora:

1. Pretvoriti traženi naziv u ključ na isti način kao pri pohrani (`trim` i `toLowerCase(Locale.ROOT)`).
2. Pokušati dohvatiti klub pomoću `get(kljuc)`.
3. Ako klub postoji, vratiti objekt `NogometniKlub`.
4. Ako klub ne postoji, baciti postojeću iznimku `KlubNijePronadenException`.

**Nemojte uklanjati vlastitu iznimku niti obradu pomoću `try` i `catch`.** Neuspješna pretraga i dalje prikazuje poruku i vraća korisnika na glavni izbornik. Nije potrebno prolaziti kroz sve parove u mapi kako bi se pronašao klub.

---

## 6. Jedinstveni gradovi klubova pomoću `Set`

U klasi `Main` dodajte pomoćnu statičku metodu:

```java
private static void ispisiGradoveKlubova(
        Map<String, NogometniKlub> kluboviPoNazivu)
```

Metoda mora:

1. Stvoriti prazan `Set<String>` pomoću implementacije `HashSet`.
2. Proći kroz sve klubove u mapi koristeći `kluboviPoNazivu.values()`.
3. U skup dodati grad svakog kluba pomoću `add(...)`.
4. Ispisati naslov `Gradovi klubova:` i svaki grad iz skupa u zasebnom retku.
5. Ako je skup prazan, ispisati `Nema unesenih gradova.`.

Primjer stvaranja skupa:

```java
Set<String> gradoviKlubova = new HashSet<>();

for (NogometniKlub klub : kluboviPoNazivu.values()) {
    gradoviKlubova.add(klub.getGrad());
}
```

Ako su unesena dva kluba iz Splita i jedan klub iz Zagreba, grad `Split` smije se ispisati **samo jednom**. Za ovaj zadatak dovoljno je da se isti grad prepoznaje kada je unesen potpuno jednako (npr. oba puta `Split`); posebna obrada različitih velikih i malih slova u nazivima gradova nije obvezna.

**Napomena:** `HashSet` ne jamči redoslijed elemenata. Redoslijed ispisa gradova nije važan i nije potrebno dodatno sortiranje.

---

## 7. Izmjena glavnog izbornika

Zadržite postojeće pretraživanje kluba i završetak programa te dodajte novu opciju za ispis gradova:

```text
===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
0 - Završi program
Odabir:
```

**Ponašanje izbornika:**

- Odabir `1`: korisnik unosi naziv kluba; pronađeni klub ispisuje se kao dosad, zajedno s detaljima trenera, igrača, navijača, građevina i dodatnim ispisima navijača.
- Odabir `2`: poziva se `ispisiGradoveKlubova(kluboviPoNazivu)`, nakon čega se ponovno prikazuje glavni izbornik.
- Odabir `0`: program završava kao u prethodnim pripremama.

Za provjeru odabira koristite postojeću metodu `ExceptionHandler.unesiOdabir(...)`, uz dopušten raspon od `0` do `2`. Neispravan unos mora ponoviti samo odabir.

**I dalje vrijedi:** u programu se koristi jedan `Scanner`, svi korisnički unosi prolaze kroz `ExceptionHandler`, a `Scanner` se zatvara u bloku `finally`. Za rad sa zbirkama nisu potrebni novi izbornici, brisanje klubova, sortiranje ni složenije operacije.

---

## 8. Primjer rada programa nakon nadogradnje

Primjer prikazuje unos **dvaju različitih klubova** iz istoga grada, ispis jedinstvenih gradova i pretragu neovisnu o velikim i malim slovima. Unos trenera, igrača, navijača i građevina te detaljni ispisi ostaju jednaki prethodnim pripremama; radi preglednosti pojedini koraci prikazani su skraćeno.

```text
Koliko klubova želite unijeti: 2

===== UNOS KLUBA 1 =====
Naziv kluba: Hajduk
Grad: Split
Godina osnivanja: 1911
(Unos trenera, igrača, navijača i građevina kao dosad.)

===== UNOS KLUBA 2 =====
Naziv kluba: RNK Split
Grad: Split
Godina osnivanja: 1912
(Unos trenera, igrača, navijača i građevina kao dosad.)

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
0 - Završi program
Odabir: 2

Gradovi klubova:
Split

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
0 - Završi program
Odabir: 1
Unesite naziv kluba: hAjDuK

===== HAJDUK =====
Grad: Split
Godina osnivanja: 1911
(Postojeći detaljan ispis trenera, igrača, navijača i građevina.)
(Postojeći ispis ukupnog broja kreveta.)
Broj navijača: 2
Popis imena navijača:
Luka Kovač
Marija Babić

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
0 - Završi program
Odabir: 0
Program je završio.
```

U mapi se nazivi klubova iz primjera spremaju kao ključevi `hajduk` i `rnk split`. Pretraga `hAjDuK` normalizira se u `hajduk` i pronalazi prvi klub. Grad `Split` u skupu se pojavljuje samo jednom. Pretpostavlja se da su pri unosu prvog kluba uneseni navijači Luka Kovač i Marija Babić. Postojeći detaljni ispisi mogu biti drugačije oblikovani, ali **svi podaci iz prethodnih priprema moraju ostati dostupni**.
