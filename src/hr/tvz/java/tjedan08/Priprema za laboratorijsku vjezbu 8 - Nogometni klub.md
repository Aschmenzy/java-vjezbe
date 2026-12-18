# Priprema za laboratorijsku vježbu 8 – Nogometni klub

## Cilj pripreme

Nadogradite **postojeću Java konzolnu aplikaciju za evidenciju nogometnih klubova** iz prethodnih laboratorijskih priprema. Izrađujete samo tražene promjene; **sve prethodne funkcionalnosti i pravila koja ovdje nisu izmijenjena i dalje vrijede**.

Naglasak je na **radu s datotekama u Javi**:

- učitavanje podataka iz tekstualne datoteke (`.txt`) i datoteke u formatu JSON (`.json`)
- zapisivanje rezultata istodobno u konzolu i u `ispis.txt`
- zapisivanje pogrešaka pri obradi datoteka i neočekivanih iznimki u `errors.txt`
- uporaba `Path`, `Files`, tekstualnih tokova i bloka `try-with-resources`
- **serijalizacija i deserijalizacija** postojeće evidencije klubova u binarnu datoteku

**Preduvjet:** funkcionalna aplikacija iz sedme pripreme, uključujući `Map<String, NogometniKlub>`, liste igrača i građevina, `KlupskaEvidencija<Navijac>`, lambda izraze, izbornik s opcijama `0`–`3`, `ExceptionHandler` i postojeće iznimke. Za izradu i pokretanje koristi se **Java 25**.

**Važno:** u ovoj se pripremi **početni podaci više ne unose ručno**. Umjesto dosadašnjeg unosa klubova, trenera, igrača, navijača i građevina program ih učitava iz **dviju ulaznih datoteka**. Pretraga, ispis gradova, pregled svih klubova i svi ispisi iz sedme pripreme ostaju dostupni. **JSON nije isto što i binarna Java serijalizacija**: oba postupka koriste se zasebno.

Za pitanja vezana uz pripremu javiti se na **mario.seider@tvz.hr**, uz **marko.tomic@tvz.hr** u CC-u.

---

## 1. Polazno stanje i novi način rada

U sedmoj pripremi aplikacija nakon ručnog unosa prikazuje glavni izbornik. Klubovi su spremljeni u `HashMap`, igrači i građevine u `List`, a navijači u generičkoj evidenciji. Pretraga jednog kluba i dalje koristi `getOpis()`, uz sortiranje igrača i navijača te brojanje napadača.

U osmoj pripremi tijek rada treba biti sljedeći:

1. Pri pokretanju program učitava klubove, trenere i građevine iz `podaci/klubovi.txt`.
2. Zatim iz `podaci/clanovi.json` učitava igrače i navijače te ih pridružuje postojećim klubovima.
3. Ispisuje kratku informaciju o broju učitanih objekata i prikazuje **postojeći izbornik**.
4. Informativne rezultate ispisuje **u konzolu i u `ispis.txt`**; pogreške zapisuje u `errors.txt`.
5. Novim opcijama izbornika omogućuje spremanje cijele evidencije u `klubovi.ser` i njezino ponovno učitavanje.

Pohrana u mapi i dalje koristi ključ `naziv.trim().toLowerCase(Locale.ROOT)`. Liste i evidencija navijača moraju biti inicijalizirane čak i ako u datotekama za pojedini klub nema odgovarajućih podataka.

## 2. Organizacija projekta i datoteka

Zadržite postojeće pakete i klase. Za rad s datotekama uvedite novi paket `hr.tvz.nogomet.datoteke` i dvije klase:

```text
src/hr/tvz/nogomet/
├── aplikacija/
│   └── Main.java                         // IZMJENA
├── datoteke/
│   ├── DatotecniServis.java              // NOVO
│   └── ClanKlubaDto.java                 // NOVO, podaci iz JSON-a
├── apstraktne/
│   ├── Osoba.java                        // IZMJENA: Serializable
│   └── Gradjevina.java                   // IZMJENA: Serializable
├── klase/
│   └── NogometniKlub.java                // IZMJENA: Serializable
├── genericki/
│   └── KlupskaEvidencija.java            // IZMJENA: Serializable
└── zapisi/
    └── Adresa.java                       // IZMJENA: Serializable

lib/
└── gson-2.15.0.jar                        // VANJSKA BIBLIOTEKA, RUČNO DODANA

podaci/
├── klubovi.txt                           // ULAZ
└── clanovi.json                          // ULAZ

ispis.txt                                 // IZLAZ
errors.txt                                // POGREŠKE
klubovi.ser                               // BINARNO SPREMLJENO STANJE
```

`DatotecniServis` zadužen je za učitavanje, zapisivanje, prijavu pogrešaka te serijalizaciju i deserijalizaciju. `ClanKlubaDto` predstavlja **podatke pročitane iz JSON-a**, a ne novu vrstu osobe u modelu kluba.

**Napomena o putanjama:** navedene relativne putanje odnose se na **radnu mapu iz koje se pokreće program**, a ne na mapu `src`. Ulaznu mapu `podaci` i njezine datoteke pripremite prije pokretanja. Tekstualne datoteke čitajte i pišite u **UTF-8** kodiranju.

## 3. Učitavanje klubova, trenera i građevina iz `klubovi.txt`

Datoteka sadrži **jedan zapis u svakom retku**. Polja su odvojena točkom-zarezom (`;`), a prva oznaka određuje vrstu zapisa. Prazne retke i retke koji počinju znakom `#` zanemarite.

### 3.1. Dopušteni zapisi

| Oznaka | Redoslijed polja nakon oznake |
| --- | --- |
| `KLUB` | naziv kluba; grad; godina osnivanja; ime trenera; prezime trenera; godina rođenja trenera; godine iskustva trenera |
| `STADION` | naziv kluba; naziv građevine; ulica; kućni broj; grad; kapacitet; godina izgradnje; natkriven (`true`/`false`) |
| `MEDICINSKA_ORDINACIJA` | naziv kluba; naziv građevine; ulica; kućni broj; grad; broj ambulanti; ima hitnu službu (`true`/`false`) |
| `SPORTSKI_DOM` | naziv kluba; naziv građevine; ulica; kućni broj; grad; broj kreveta; ima blagovaonicu (`true`/`false`) |

Svi redci `KLUB` moraju se nalaziti **prije redaka za građevine**. Na taj se način građevine mogu pridružiti već učitanom klubu. Za usporedbu naziva kluba koristite isto pravilo normalizacije kao u šestoj pripremi.

### 3.2. Primjer datoteke `podaci/klubovi.txt`

```text
# Klubovi i treneri
KLUB;Hajduk;Split;1911;Ivan;Horvat;1975;15
KLUB;Dinamo;Zagreb;1945;Petar;Novak;1970;20

# Građevine
STADION;Hajduk;Poljud;Ulica Mediteranskih igara;2;Split;33000;1979;false
SPORTSKI_DOM;Dinamo;Sportski dom Maksimir;Maksimirska;50;Zagreb;25;true
```

**Zahtjevi:**

1. Čitajte datoteku redak po redak i na temelju oznake stvorite odgovarajući postojeći objekt (`NogometniKlub`, `Trener`, `Stadion`, `MedicinskaOrdinacija` ili `SportskiDom`).
2. Novostvorenom klubu inicijalizirajte prazne `List<Igrac>`, `List<Gradjevina>` i `KlupskaEvidencija<Navijac>`, a zatim ga dodajte u mapu.
3. Za građevine stvorite postojeći `record Adresa` i objekt odgovarajuće podklase `Gradjevina`; dodajte ga u listu građevina pripadajućeg kluba.
4. Provjeravajte broj polja i vrijednosti prema pravilima iz prethodnih priprema. Dva kluba ne smiju imati isti normalizirani naziv.
5. Za tri opcionalna podatka stadiona prazan tekst između dva razdjelnika znači `null`; ostali obvezni podaci ne smiju biti prazni.
6. Ako je pojedini redak neispravan, **zapišite pogrešku u `errors.txt`, preskočite taj redak i nastavite** s preostalim retcima. Ne prikazujte ponovni unos s tipkovnice.

Za razdvajanje polja pripazite da se sačuvaju i prazna polja (primjerice neuneseni kapacitet stadiona). Nije potrebno podržavati točku-zarez kao dio naziva, ulica ili drugih tekstualnih podataka.

## 4. Učitavanje igrača i navijača iz `clanovi.json`

Druga ulazna datoteka sadrži **JSON polje** čiji svaki element predstavlja jednog igrača ili navijača. Svaki zapis obvezno sadrži naziv kluba kojemu osoba pripada te oznaku `vrsta` s vrijednošću `IGRAC` ili `NAVIJAC`.

### 4.1. Primjer datoteke `podaci/clanovi.json`

```json
[
  {
    "klub": "Hajduk",
    "vrsta": "IGRAC",
    "ime": "Marko",
    "prezime": "Marić",
    "godinaRodjenja": 1998,
    "brojDresa": 9,
    "pozicija": "NAPADAC"
  },
  {
    "klub": "Hajduk",
    "vrsta": "NAVIJAC",
    "ime": "Ana",
    "prezime": "Horvat",
    "godinaRodjenja": 1995,
    "brojPosjecenihUtakmica": 8,
    "glasnocaNavijanja": 6
  },
  {
    "klub": "Dinamo",
    "vrsta": "IGRAC",
    "ime": "Luka",
    "prezime": "Kovač",
    "godinaRodjenja": 2002,
    "brojDresa": 4,
    "pozicija": "VEZNJAK"
  }
]
```

### 4.2. Klasa `ClanKlubaDto`

U novoj klasi definirajte polja potrebna za čitanje gornjeg JSON-a: `klub`, `vrsta`, `ime`, `prezime`, `godinaRodjenja`, `brojDresa`, `pozicija`, `brojPosjecenihUtakmica` i `glasnocaNavijanja`.

Napravite **javni konstruktor bez parametara** i odgovarajuće get/set metode. Brojčana polja koja nisu zajednička objema vrstama osoba neka budu tipa `Integer` kako bi nedostajuće vrijednosti mogle ostati `null`. Ta klasa **ne nasljeđuje `Osoba`**: služi samo za prijenos podataka iz datoteke u postojeće klase `Igrac` i `Navijac`.

### 4.3. JSON biblioteka u običnom Java projektu (bez Mavena)

U priloženim prezentacijama JSON je prikazan pomoću **JSON-B**, ali on nije dio standardnog JDK-a i za njega je potrebno dodati API, implementaciju i pripadajuće biblioteke. Budući da se u laboratorijskim pripremama koristi **običan Java 25 projekt, bez Mavena i Gradlea**, u ovoj pripremi umjesto JSON-B-a koristite **Gson**. Gson nije ugrađen u Javu, ali je za ovaj jednostavan zadatak dovoljno ručno dodati jednu JAR datoteku.

**Postupak pripreme projekta:**

1. S [Maven Centrala – Gson 2.15.0](https://central.sonatype.com/artifact/com.google.code.gson/gson/2.15.0) preuzmite datoteku `gson-2.15.0.jar` (preuzima se samo JAR, **ne treba instalirati Maven**).
2. U korijenu svojeg postojećeg Java projekta napravite mapu `lib` i u nju spremite preuzeti JAR.
3. Dodajte `lib/gson-2.15.0.jar` u **classpath / Libraries** projekta. Primjerice, u IntelliJ IDEA: **File → Project Structure → Modules → Dependencies → + → JARs or Directories**. Ako koristite drugi razvojni alat, dodajte datoteku kao vanjsku biblioteku.
4. Provjerite da je biblioteka dostupna **i pri prevođenju i pri pokretanju**. Ne treba stvarati `pom.xml` ni mijenjati projekt u Maven projekt.

Za čitanje `clanovi.json` koristite klasu `Gson` i pripremljeni `ClanKlubaDto`. Primjer načina pretvorbe sadržaja JSON polja u objekte:

```java
String json = Files.readString(Path.of("podaci", "clanovi.json"), StandardCharsets.UTF_8);
Gson gson = new Gson();
ClanKlubaDto[] clanovi = gson.fromJson(json, ClanKlubaDto[].class);
```

Dodajte odgovarajuće `import` naredbe, uključujući `com.google.gson.Gson` te klase `Files`, `Path` i `StandardCharsets`. Ako je rezultat `null` (npr. prazna JSON datoteka), obradite ga kao pogrešku. Pogreške pretvorbe i neispravan JSON obradite te zabilježite u `errors.txt` (npr. `JsonParseException`). Valjanost pojedinih podataka i dalje **sami provjeravate** nakon čitanja, prije stvaranja objekata `Igrac` i `Navijac`.

**Važno:** Gson koristite samo za učitavanje jednostavnih zapisa `ClanKlubaDto`. **Ne pokušavajte njime izravno učitati cijeli model nogometnog kluba**, koji uključuje nasljeđivanje i različite vrste građevina. Binarna serijalizacija cijele evidencije ostaje zaseban zadatak iz poglavlja 7, koristeći standardne Java klase `ObjectOutputStream` i `ObjectInputStream`, bez dodatnih biblioteka.

**Zahtjevi:**

1. Pročitajte sadržaj JSON datoteke i pretvorite ga u objekte `ClanKlubaDto`.
2. Pronađite klub prema polju `klub` koristeći postojeću mapu i normalizaciju naziva.
3. Za `IGRAC` stvorite `Igrac` i dodajte ga u postojeću listu igrača; za `NAVIJAC` stvorite `Navijac` i dodajte ga u `KlupskaEvidencija<Navijac>`.
4. Primijenite postojeća pravila valjanosti podataka, uključujući dopuštene pozicije igrača, broj dresa i glasnoću navijanja.
5. Ako je pojedini zapis neispravan ili se odnosi na nepostojeći klub, zabilježite pogrešku i nastavite s ostalim zapisima. Ako je **cijela JSON datoteka neispravnog formata**, zabilježite pogrešku i zadržite već učitane klubove i građevine.

U ovoj pripremi nije potrebno zapisivati podatke natrag u JSON niti dodavati nove vrste osoba ili građevina.

## 5. Ispis istodobno u konzolu i `ispis.txt`

U klasi `DatotecniServis` osigurajte zajednički način ispisa **informativnog teksta na dva odredišta**: u konzolu i u datoteku `ispis.txt`.

- Na početku svakog pokretanja `ispis.txt` se **stvara ili prazni**, tako da sadrži rezultate trenutačnog izvođenja.
- U oba odredišta zapisuje se **isti tekst**: informacija o učitavanju, glavni izbornik, ispis pronađenog kluba (`getOpis()`), gradovi klubova, pregled svih klubova te poruke o uspješnom spremanju i učitavanju stanja.
- Poruke kojima se traži unos s tipkovnice mogu ostati **samo u konzoli**. Korisnički upisani tekst nije potrebno kopirati u datoteku.
- Zadržite ponašanje iz sedme pripreme: detalji kluba prikazuju se **tek nakon odabira pretrage**, ne automatski prije izbornika.

**Važno:** nemojte duplicirati poslovnu logiku ispisa. Oblikujte tekst jednom, pa isti rezultat pošaljite na oba odredišta. Prilikom zapisivanja koristite UTF-8, a resurse pravilno zatvorite.

## 6. Obrada pogrešaka i datoteka `errors.txt`

Pogreške nastale pri čitanju i obradi ulaznih datoteka, serijalizaciji, deserijalizaciji ili drugim neočekivanim situacijama zapisujte u zasebnu datoteku **`errors.txt`**.

**Pravila zapisivanja:**

1. `errors.txt` se **nadopunjuje**: novi zapisi dodaju se na kraj, bez brisanja starijih pogrešaka. Ako datoteka ne postoji, napravite je.
2. Svaki zapis mora sadržavati **datum i vrijeme**, mjesto nastanka pogreške (datoteka i redak ili naziv operacije), vrstu pogreške i razumljivu poruku.
3. Za neočekivane iznimke dodatno zapišite **stack trace**. Za pojedinačan neispravan podatak dovoljna je jasna poruka s podatkom i njegovom lokacijom.
4. Za čitanje i pisanje obradite odgovarajuće iznimke, primjerice `IOException`; za JSON obradite pogreške parsiranja, a pri deserijalizaciji i `ClassNotFoundException`.
5. Nakon neispravnog pojedinačnog zapisa pokušajte nastaviti s ostalim podacima. Ako nedostaje ili se ne može učitati **osnovni `klubovi.txt`**, zabilježite pogrešku i uredno završite program umjesto pokretanja izbornika bez osnovnih podataka.
6. Ako se **ni `errors.txt` ne može otvoriti**, kratku poruku ispišite na `System.err`. Nemojte ponovno pokušavati zapisivati tu pogrešku u istu nedostupnu datoteku.

**Razlikujte očekivane i neočekivane situacije:** neuspješna pretraga kluba putem izbornika i neispravan odabir korisnika i dalje se obrađuju na dosadašnji način; nisu tehničke pogreške učitavanja i **ne moraju** se zapisivati u `errors.txt`.

Primjer retka datoteke `errors.txt` (kada je u ulaznoj datoteci upisan tekst umjesto kapaciteta):

```text
2026-11-20 12:00:00 | podaci/klubovi.txt, redak 6 | NumberFormatException | Neispravan kapacitet stadiona: xyz
```

Pri radu s datotekama koristite **`try-with-resources`** kako bi se otvoreni tokovi zatvarali i pri pogrešci. Postojeći jedan `Scanner` za izbornik i dalje se zatvara prema pravilima iz prethodnih priprema.

## 7. Serijalizacija i deserijalizacija evidencije klubova

Dodajte mogućnost spremanja **cijelog trenutačnog stanja mape** `Map<String, NogometniKlub>` u binarnu datoteku `klubovi.ser`, kao i ponovnog učitavanja te mape. Koristite `ObjectOutputStream` i `ObjectInputStream` uz `try-with-resources`.

### 7.1. Priprema postojećih tipova

Za uspješnu serijalizaciju **cijelog grafa objekata** potrebno je da su serijalizabilni i objekti koje klub sadrži:

- `NogometniKlub` implementira `Serializable`.
- Apstraktne klase `Osoba` i `Gradjevina` implementiraju `Serializable`; njihove postojeće podklase time nasljeđuju tu mogućnost.
- Generička klasa `KlupskaEvidencija<T extends Osoba>` implementira `Serializable`.
- `record Adresa` također implementira `Serializable`.
- `String`, nabrajanje `Pozicija` te standardne implementacije `HashMap` i `ArrayList` ne zahtijevaju dodatnu prilagodbu.

U serijalizabilnim klasama definirajte `private static final long serialVersionUID = 1L;` (u zapisu `Adresa` nije obvezno). **Nemojte uklanjati atribute** samo radi serijalizacije; nakon učitavanja trebaju ostati dostupni klub, trener, igrači, navijači i građevine.

### 7.2. Spremanje stanja

Pri odabiru spremanja:

1. Otvorite `klubovi.ser` za binarno zapisivanje.
2. Serijalizirajte **jedan objekt: cijelu mapu klubova**, a ne samo nazive klubova ili ispis iz `getOpis()`.
3. Nakon uspješnog spremanja prikažite poruku `Stanje je spremljeno u klubovi.ser.` u konzoli i u `ispis.txt`.
4. Ako spremanje ne uspije, zabilježite iznimku u `errors.txt` i ispišite kratku poruku korisniku, bez rušenja izbornika.

### 7.3. Učitavanje spremljenog stanja

Pri odabiru učitavanja:

1. Pročitajte objekt iz `klubovi.ser` i provjerite da predstavlja mapu klubova.
2. **Tek nakon uspješnog čitanja** zamijenite trenutačnu mapu učitanom mapom. Ako čitanje ne uspije, prethodno stanje ostaje sačuvano.
3. Prikažite poruku `Stanje je učitano iz klubovi.ser.` i broj učitanih klubova na oba izlazna odredišta.
4. Nastavite s istim izbornikom. Pretraga i svi ispisi moraju raditi nad **deserijaliziranim objektima**, uključujući igrače, navijače i građevine.

Pri pokretanju se **uvijek prvo učitavaju `.txt` i `.json` datoteke**. Binarno spremljeno stanje učitava se **samo kada korisnik odabere odgovarajuću opciju**. Datoteku `klubovi.ser` smatrajte pouzdanom samo ako ju je izradila vlastita aplikacija; nije potrebno podržavati učitavanje proizvoljnih binarnih datoteka s interneta.

## 8. Izmjena glavnog izbornika

Postojeći izbornik iz sedme pripreme proširite dvjema opcijama:

```text
===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
4 - Spremi stanje u datoteku
5 - Učitaj spremljeno stanje
0 - Završi program
Odabir:
```

- Odabiri `1`, `2` i `3` rade kao u sedmoj pripremi, samo nad podacima učitanima iz datoteka.
- Odabir `4` sprema cijelu mapu u `klubovi.ser`.
- Odabir `5` učitava mapu iz `klubovi.ser` i zamjenjuje trenutačnu evidenciju samo ako je čitanje uspješno.
- Odabir `0` završava program uz pravilno zatvaranje resursa.

Za odabir i naziv kluba i dalje koristite postojeći `ExceptionHandler`. Raspon za odabir izbornika sada je **`0`–`5`**. Nove opcije ne smiju mijenjati sortiranje igrača, sortiranje navijača, brojanje napadača ili način pretrage.

---

## 9. Primjer rada programa nakon nadogradnje

Primjer koristi **točno sadržaj datoteka** `klubovi.txt` i `clanovi.json` iz poglavlja 3.2. i 4.1. Prikazani su relevantni dijelovi ispisa; postojeći detalji trenera, građevina i navijača prikazuju se kao u prethodnim pripremama.

### 9.1. Očekivani ispis u konzoli

```text
Učitavanje podataka iz datoteka...
Učitano klubova: 2
Učitano igrača: 2
Učitano navijača: 1
Učitano građevina: 2

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
4 - Spremi stanje u datoteku
5 - Učitaj spremljeno stanje
0 - Završi program
Odabir: 3

Popis nogometnih klubova:
Hajduk - Split
Dinamo - Zagreb

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
4 - Spremi stanje u datoteku
5 - Učitaj spremljeno stanje
0 - Završi program
Odabir: 1
Unesite naziv kluba: hajduk

===== HAJDUK =====
Grad: Split
Godina osnivanja: 1911
Trener: Ivan Horvat

Igrači:
1. Marko Marić, 1998., dres 9, NAPADAC
Broj napadača: 1

Navijači:
1. Ana Horvat, 1995., 8 posjećenih utakmica, glasnoća 6/10

Građevine:
1. Stadion: Poljud
   Adresa: Ulica Mediteranskih igara 2, Split
   Kapacitet: 33000 gledatelja
   Godina izgradnje: 1979
   Natkriven: false

Ukupan broj kreveta: 0
Broj navijača: 1
Popis imena navijača:
Ana Horvat

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
4 - Spremi stanje u datoteku
5 - Učitaj spremljeno stanje
0 - Završi program
Odabir: 4
Stanje je spremljeno u klubovi.ser.

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
4 - Spremi stanje u datoteku
5 - Učitaj spremljeno stanje
0 - Završi program
Odabir: 5
Stanje je učitano iz klubovi.ser.
Broj učitanih klubova: 2

===== NOGOMETNI KLUBOVI =====
1 - Pretraži klub
2 - Ispiši gradove klubova
3 - Ispiši sve klubove
4 - Spremi stanje u datoteku
5 - Učitaj spremljeno stanje
0 - Završi program
Odabir: 0
Program je završio.
```

### 9.2. Očekivani sadržaj izlaznih datoteka

**`ispis.txt`** sadrži iste informativne retke koji su prikazani u konzoli: informacije o učitavanju, izbornike, popis klubova, opis pronađenog kluba te potvrde spremanja i učitavanja. Redci kojima se traži unos (`Odabir:` i `Unesite naziv kluba:`) ne moraju biti zapisani. Primjer dijela datoteke:

```text
Učitavanje podataka iz datoteka...
Učitano klubova: 2
Učitano igrača: 2
Učitano navijača: 1
Učitano građevina: 2

Popis nogometnih klubova:
Hajduk - Split
Dinamo - Zagreb

Stanje je spremljeno u klubovi.ser.
Stanje je učitano iz klubovi.ser.
Broj učitanih klubova: 2
```

U stvarnoj datoteci nalaze se i izbornici te puni opisi klubova kada ih korisnik zatraži.

**`errors.txt`** pri urednom izvođenju može biti prazan. Ako se, primjerice, u retku stadiona umjesto broja `33000` upiše `xyz`, program bilježi pogrešku s brojem retka, preskače taj stadion i nastavlja učitavanje drugih zapisa. U konzoli treba prikazati kratku poruku da je došlo do problema s određenim zapisom.

**`klubovi.ser`** je binarna datoteka. Njezin sadržaj nije namijenjen čitanju kao tekst; uspješnost spremanja provjerava se **učitavanjem** i ponovnom pretragom kluba.

**Napomene:**

- `HashMap` i `HashSet` i dalje ne jamče redoslijed ispisa, pa redoslijed klubova i gradova može biti drugačiji od prikazanoga.
- U primjeru je prikazan samo jedan igrač i jedan navijač Hajduka, ali program mora podržavati proizvoljan broj unosa iz datoteka.
- Učitanim podacima pristupajte kroz postojeće klase i njihove metode. **Ne zamjenjujte `NogometniKlub` običnim tekstualnim zapisima** niti serijalizirajte samo ispis umjesto objekata.
