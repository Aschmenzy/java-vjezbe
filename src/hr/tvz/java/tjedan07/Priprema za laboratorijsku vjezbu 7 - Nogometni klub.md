# Priprema za laboratorijsku vježbu 7 – Nogometni klub

## Cilj pripreme

Nadogradite **postojeću Java konzolnu aplikaciju za evidenciju nogometnih klubova** iz prethodnih laboratorijskih priprema. Izrađujete samo tražene promjene; **sve prethodne funkcionalnosti i pravila koja ovdje nisu izmijenjena i dalje vrijede**.

Naglasak je na primjeni **lambda izraza i osnovnih operacija Stream API-ja**:

- uporaba lambda izraza s metodama `forEach()` i `Map.forEach()`
- sortiranje objekata pomoću `sorted()` i lambda izraza za usporedbu
- filtriranje elemenata metodom `filter()` i brojanje metodom `count()`
- rad s tokovima nad postojećim listama i generičkom evidencijom

**Preduvjet:** funkcionalna aplikacija iz šeste pripreme, s kolekcijama `List`, `Set` i `Map`, klasom `ExceptionHandler`, generičkom evidencijom navijača i postojećom obradom iznimki. Za izradu i pokretanje aplikacije koristi se **Java 25**.

**Važno:** Ne uvodite nove klase ni atribute. Nadograđuju se postojeći ispisi, dodaju se tri kratke metode i **jedna nova opcija glavnog izbornika**. Za tražene obrade zbirki obvezno koristite lambda izraze i Stream API, a ne zamjenske `for` ili `for-each` petlje.

Za pitanja vezana uz pripremu javiti se na **mario.seider@tvz.hr**, uz **marko.tomic@tvz.hr** u CC-u.

---

## 1. Polazno stanje i novi zadatak

U šestoj pripremi igrači i građevine pohranjuju se u liste, navijači u generičku evidenciju `KlupskaEvidencija<Navijac>`, a klubovi u mapu `Map<String, NogometniKlub>`. Program omogućuje siguran unos, pretraživanje kluba i ispis jedinstvenih gradova.

U sedmoj pripremi potrebno je:

1. **Sortirati igrače pri ispisu** uzlazno prema broju dresa.
2. **Sortirati navijače pri ispisu** silazno prema broju posjećenih utakmica.
3. **Izračunati broj napadača** pomoću `filter()` i `count()`.
4. **Ispisati jedinstvene gradove** uporabom `forEach()` i lambda izraza.
5. **Dodati pregled svih klubova iz mape** uporabom `Map.forEach()` i lambda izraza.

Svi dosadašnji podaci, uključujući trenere i građevine, ostaju nepromijenjeni.

## 2. Organizacija projekta

Zadržite postojeće pakete i klase. Mijenjaju se samo tri datoteke:

```text
src/hr/tvz/nogomet/
├── aplikacija/
│   └── Main.java                  // IZMJENA
├── klase/
│   └── NogometniKlub.java         // IZMJENA
└── genericki/
    └── KlupskaEvidencija.java     // IZMJENA
```

Koristite postojeće get metode i tipove podataka. Dodajte potrebne `import` naredbe. Nije potrebno mijenjati način pohrane klubova, igrača, navijača ili građevina.

---

## 3. Sortiranje igrača po broju dresa

U klasi `NogometniKlub` prilagodite dio metode `getOpis()` koji ispisuje igrače.

**Zahtjevi:**

1. Igrače ispišite **uzlazno prema broju dresa**, od najmanjeg prema najvećem.
2. Za sortiranje koristite `stream()`, `sorted()` i **lambda izraz** koji uspoređuje brojeve dresova dvaju igrača.
3. Za prolazak kroz sortirani tok i sastavljanje ispisa koristite `forEach()`.
4. Zadržite sve podatke o igračima koji su se i do sada prikazivali. Mijenja se **samo redoslijed ispisa**.
5. Nemojte trajno sortirati izvornu listu `List<Igrac>` metodom `sort()`.

Primjer lambda izraza za usporedbu dvaju cijelih brojeva:

```java
(prvi, drugi) -> Integer.compare(prvi, drugi)
```

Prilagodite usporedbu **brojevima dresova objekata `Igrac`**. Ako klub nema igrača, zadržite dosadašnji način prikaza praznog popisa.

## 4. Sortiranje navijača po broju posjećenih utakmica

Navijači su pohranjeni u generičkoj klasi `KlupskaEvidencija<Navijac>`, koja interno koristi `List<T>`. Kako biste mogli primijeniti Stream API bez mijenjanja pohranjenih podataka, u klasu `KlupskaEvidencija<T extends Osoba>` dodajte javnu metodu:

```java
public Stream<T> stream()
```

Metoda treba **vratiti tok elemenata postojeće interne liste**. Za povratni tip `Stream<T>` upotrijebite odgovarajući `import` iz paketa `java.util.stream`. Nemojte mijenjati postojeće metode `dodaj`, `dohvati`, `brojElemenata` i `jePrazna`.

U klasi `NogometniKlub` zatim prilagodite dio metode `getOpis()` koji ispisuje navijače.

**Zahtjevi:**

1. Dohvatite tok navijača pozivom nove metode `navijaci.stream()`.
2. Navijače sortirajte metodom `sorted()` i **lambda izrazom** prema broju posjećenih utakmica, ali **silazno** – od najvećeg broja prema najmanjem.
3. Za prolazak kroz sortirani tok i sastavljanje ispisa koristite `forEach()`.
4. Zadržite dosadašnje podatke o navijačima (ime, prezime, godina rođenja, broj posjećenih utakmica i glasnoća navijanja).
5. Ne mijenjajte stvarni redoslijed elemenata unutar evidencije. Ako nema navijača, zadržite dosadašnji način prikaza prazne evidencije.

**Napomena:** Ovo je namjerno drugačije sortiranje od igrača: **igrači se sortiraju uzlazno po broju dresa, a navijači silazno po broju posjećenih utakmica**. Pri usporedbi cijelih brojeva za silazni redoslijed možete obrnuti redoslijed argumenata u `Integer.compare(...)`.

Postojeće pomoćne metode `ispisiBrojElemenata(...)` i `ispisiImenaOsoba(...)` iz pete pripreme ostaju nepromijenjene; novi redoslijed obvezan je za **detaljan ispis navijača unutar `getOpis()`**.

## 5. Broj napadača pomoću `filter()` i `count()`

U klasu `NogometniKlub` dodajte javnu metodu:

```java
public long getBrojNapadaca()
```

Metoda mora:

1. Napraviti tok iz postojeće liste igrača pomoću `stream()`.
2. Metodom `filter()` i **lambda izrazom** zadržati samo igrače kojima je pozicija `Pozicija.NAPADAC`.
3. Metodom `count()` vratiti broj takvih igrača.

Primjer oblika filtriranja (uvjet prilagodite zadatku):

```java
.filter(element -> /* uvjet za zadržavanje elementa */)
```

U metodi `getOpis()` dodajte redak **nakon popisa igrača**:

```text
Broj napadača: 2
```

Vrijednost mora biti rezultat poziva `getBrojNapadaca()`. Ako klub nema napadača ili nema nijednog igrača, ispisuje se `Broj napadača: 0`.

## 6. Lambda izrazi pri ispisu gradova

U klasi `Main` prilagodite postojeću metodu:

```java
private static void ispisiGradoveKlubova(
        Map<String, NogometniKlub> kluboviPoNazivu)
```

Metoda i dalje treba stvoriti `HashSet<String>`, prikupiti gradove svih klubova te ih ispisati bez ponavljanja.

**Promjena:** umjesto dosadašnjih petlji koristite dva poziva `forEach()` s **lambda izrazima**:

1. Prođite kroz `kluboviPoNazivu.values()` i dodajte grad svakog kluba u skup.
2. Prođite kroz dobiveni skup i ispišite svaki grad u zasebnom retku.

Zadržite naslov `Gradovi klubova:` i poruku `Nema unesenih gradova.` ako skup ostane prazan. Redoslijed gradova nije važan jer `HashSet` ne jamči redoslijed elemenata.

## 7. Pregled svih nogometnih klubova pomoću `Map.forEach()`

U klasi `Main` dodajte pomoćnu statičku metodu:

```java
private static void ispisiSveKlubove(
        Map<String, NogometniKlub> kluboviPoNazivu)
```

**Zahtjevi:**

1. Ispišite naslov `Popis nogometnih klubova:`.
2. Prođite kroz sve parove ključa i vrijednosti u mapi pozivom **`kluboviPoNazivu.forEach(...)`**.
3. Kao argument metode `forEach()` koristite **lambda izraz s dva parametra**: prvi predstavlja ključ (`String`), a drugi objekt kluba (`NogometniKlub`).
4. Za svaki klub ispišite **njegov izvorni naziv i grad**, primjerice `Hajduk - Split`, koristeći get metode objekta kluba.
5. Ne ispisujte normalizirane ključeve mape kao nazive klubova (npr. `hajduk` umjesto `Hajduk`). Nije potrebno ispisivati potpuni `getOpis()`.

Primjer oblika lambde za mapu:

```java
mapa.forEach((kljuc, vrijednost) -> {
    // obrada jednog para kljuc - vrijednost
});
```

**Napomena:** `HashMap` ne jamči redoslijed elemenata. Klubove **nije potrebno sortirati**; cilj je pokazati uporabu lambde koja prima ključ i vrijednost iz mape.

## 8. Izmjena glavnog izbornika

Zadržite postojeće opcije i dodajte novu opciju `3` za ispis svih klubova:

```text
===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
0 - Završi program
Odabir:
```

- Odabir `1`: pretraga i prikaz pronađenog kluba kao dosad, uz sortirane igrače, sortirane navijače i broj napadača.
- Odabir `2`: postojeći ispis gradova, sada s lambda izrazima.
- Odabir `3`: poziv nove metode `ispisiSveKlubove(kluboviPoNazivu)` i povratak na glavni izbornik.
- Odabir `0`: završetak programa.

Za unos odabira i dalje koristite `ExceptionHandler.unesiOdabir(...)`, sada uz dopušteni raspon od **`0` do `3`**. Pogrešan unos mora ponavljati samo odabir.

---

## 9. Primjer rada programa nakon nadogradnje

Primjer prikazuje unos **triju klubova**, ispis svih klubova iz mape, ispis jedinstvenih gradova te pretraživanje kluba s **igračima sortiranima uzlazno po broju dresa** i **navijačima sortiranima silazno po broju posjećenih utakmica**. Unos trenera i građevina ostaje kao u prethodnim pripremama; pojedini koraci skraćeni su radi preglednosti.

```text
Koliko klubova želite unijeti: 3

===== UNOS KLUBA 1 =====
Naziv kluba: Hajduk
Grad: Split
Godina osnivanja: 1911
[Unos trenera kao u prethodnoj pripremi]

Koliko igrača želite unijeti: 3
--- IGRAČ 1 ---
Ime: Marko
Prezime: Marić
Godina rođenja: 1998
Broj dresa: 9
Pozicija (1 - VRATAR, 2 - BRANIC, 3 - VEZNJAK, 4 - NAPADAC): 4

--- IGRAČ 2 ---
Ime: Ivan
Prezime: Perić
Godina rođenja: 2000
Broj dresa: 4
Pozicija (1 - VRATAR, 2 - BRANIC, 3 - VEZNJAK, 4 - NAPADAC): 2

--- IGRAČ 3 ---
Ime: Luka
Prezime: Kovač
Godina rođenja: 2002
Broj dresa: 11
Pozicija (1 - VRATAR, 2 - BRANIC, 3 - VEZNJAK, 4 - NAPADAC): 4

Koliko navijača želite unijeti: 3
--- NAVIJAČ 1 ---
Ime: Ana
Prezime: Horvat
Godina rođenja: 1995
Broj posjećenih utakmica: 8
Glasnoća navijanja (1-10): 6

--- NAVIJAČ 2 ---
Ime: Petar
Prezime: Novak
Godina rođenja: 1999
Broj posjećenih utakmica: 25
Glasnoća navijanja (1-10): 9

--- NAVIJAČ 3 ---
Ime: Mia
Prezime: Kovač
Godina rođenja: 2001
Broj posjećenih utakmica: 14
Glasnoća navijanja (1-10): 7

[Unos građevina kao u prethodnoj pripremi]

===== UNOS KLUBA 2 =====
Naziv kluba: RNK Split
Grad: Split
Godina osnivanja: 1912
[Unos trenera, igrača, navijača i građevina kao dosad]

===== UNOS KLUBA 3 =====
Naziv kluba: Dinamo
Grad: Zagreb
Godina osnivanja: 1945
[Unos trenera, igrača, navijača i građevina kao dosad]

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
0 - Završi program
Odabir: 3

Popis nogometnih klubova:
Hajduk - Split
RNK Split - Split
Dinamo - Zagreb

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
0 - Završi program
Odabir: 2

Gradovi klubova:
Split
Zagreb

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
0 - Završi program
Odabir: 1
Unesite naziv kluba: hAjDuK

===== HAJDUK =====
Grad: Split
Godina osnivanja: 1911
[Postojeći ispis trenera]

Igrači:
1. Ivan Perić, 2000., dres 4, BRANIC
2. Marko Marić, 1998., dres 9, NAPADAC
3. Luka Kovač, 2002., dres 11, NAPADAC
Broj napadača: 2

Navijači:
1. Petar Novak, 1999., 25 posjećenih utakmica, glasnoća 9/10
2. Mia Kovač, 2001., 14 posjećenih utakmica, glasnoća 7/10
3. Ana Horvat, 1995., 8 posjećenih utakmica, glasnoća 6/10

[Postojeći detaljan ispis građevina i ukupnog broja kreveta]
Broj navijača: 3
Popis imena navijača:
Ana Horvat
Petar Novak
Mia Kovač

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
0 - Završi program
Odabir: 0
Program je završio.
```

**Napomene:**

- Prikazani redoslijed klubova i gradova samo je jedan mogući rezultat: **`HashMap` i `HashSet` ne jamče redoslijed elemenata**.
- Pri pretrazi kluba obvezan je prikaz igrača **po broju dresa od najmanjeg prema najvećem** i navijača **po broju posjećenih utakmica od najvećeg prema najmanjem**, bez promjene redoslijeda pohranjenih elemenata.
- **Broj napadača: 2** dobiva se pomoću `filter()` i `count()`. Ako napadača nema, prikazuje se `Broj napadača: 0`.
- Tekstovi u uglatim zagradama označavaju postojeće dijelove unosa ili ispisa koji su **izostavljeni samo iz primjera**, ali moraju ostati u aplikaciji. Sažeti popis imena navijača iz prethodne pripreme može ostati u izvornom redoslijedu.
