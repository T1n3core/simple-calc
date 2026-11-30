# Poročilo o vaji: Razhroščevanje aplikacij v Android Studiu (SimpleCalc)

**Predmet:** Razvoj mobilnih aplikacij  
**Naloga:** Razhroščevanje v Android Studiu • SimpleCalc  

---

## 1. Pregled projekta, vmesnika in poteka izračuna

Aplikacija `SimpleCalc` vsebuje dva vnosna polja (`EditText`) za operanda, štiri gumbe za operacije (`ADD`, `SUB`, `DIV`, `MUL`) in gradnik `TextView` za izpis rezultata.

### Rezultati preizkusov delovanja:
| Preizkus | Pričakovano / Opazovano |
| :--- | :--- |
| **55 in 25, ADD** | `80.0` |
| **55 in 25, SUB** | `30.0` |
| **55 in 25, DIV** | `2.2` (natančneje `2.2000000000000002`) |
| **55 in 25, MUL** | `1375.0` |
| **Deljenje z 0 (55 in 0)** | `Infinity` (pri tipu `double`) |
| **Prazno vnosno polje** | `Error` / `NumberFormatException` (ujeto v bloku `try-catch`) |

* **Vprašanje:** Katera metoda pretvori besedilo iz EditText v število? Kje bi lahko nastala izjema pri praznem polju?  
* **Odgovor:** Metoda `Double.valueOf(operandText)` (ali `Double.parseDouble()`). Izjema `NumberFormatException` nastane v metodi `getOperand()` pri poskusu pretvorbe praznega niza (`""`) ali neveljavnega vnosa v število.

---

## 2. Zagon aplikacije v načinu Debug in prva prekinitvena točka

* **Metoda:** `compute(Calculator.Operator operator)`
* **Ime niti (Thread):** `main`
* **Opis:** Ob pritisku gumba (npr. `ADD`) se izvajanje zaustavi na nastavljeni prekinitveni točki. V pogledu *Frames* je viden sklad klicev (`onClick` -> `onAdd` -> `compute`), v *Variables* pa so vidne lokalne spremenljivke in reference na gradnike.

---

## 3. Izvajanje po korakih

| Ukaz | Kaj se zgodi? Metoda / opažanje |
| :--- | :--- |
| **Step Over (F8)** | Izvede trenutno vrstico in se premakne na naslednjo brez vstopa v metode. |
| **Step Into (F7)** | Vstopi v notranjost klicane metode v trenutni vrstici (npr. skok v `getOperand()`). |
| **Step Out (Shift+F8)** | Zaključi izvajanje trenutne metode in se vrne v klicočo metodo. |
| **Resume Program (F9)** | Nadaljuje izvajanje programa do naslednje prekinitvene točke. |

---

## 4. Prekinitvene točke in pogojno ustavljanje

* **Pogoj:** `(operandOne == 42) || (operandTwo == 42)`

| Vnos v aplikacijo | Ali se pogojna točka sproži? | Razlaga |
| :--- | :--- | :--- |
| **12 in 7** | Ne | Noben operand ni enak 42. |
| **42 in 7** | Da | `operandOne` ustreza pogoju (42). |
| **7 in 42** | Da | `operandTwo` ustreza pogoju (42). |
| **7 in 8** | Ne | Noben operand ni enak 42. |

---

## 5. Opazovanje in spreminjanje spremenljivk

| Operacija | Vnos v aplikaciji | Spremenjeno v Debug | Prikazan rezultat |
| :--- | :--- | :--- | :--- |
| **ADD** | 42 in 7 | 10 in 10 | `20.0` |
| **MUL** | 42 in 7 | 3 in 3 | `9.0` |

* **Pojasnilo:** Z ukazom *Set Value* v pogledu Variables smo vrednosti spremenili neposredno v pomnilniku med izvajanjem, zato je izračun uporabil nove vrednosti (`10 + 10 = 20` in `3 * 3 = 9`) ne glede na vnos v uporabniškem vmesniku.

---

## 6. Evaluate Expression in pregled objektov

| Izraz | Rezultat |
| :--- | :--- |
| `operandOne + operandTwo` | Vsota operandov (npr. `49.0` pri vnosu 42 in 7) |
| `operandOne * operandTwo` | Produkt operandov (npr. `294.0`) |
| `operandOne == 42` | `true` (če je vneseno 42) |
| `getHint()` | `"Enter first number"` |
| `getText().toString()` | Vneseni niz v EditTextu (npr. `"42"`) |

---

## 7. Iskanje napake: prazen vnos in Logcat

* **Vzrok napake:** Poskus pretvorbe praznega niza (`""`) v število preko `Double.valueOf()` sproži `NumberFormatException`.
* **Obravnava:** Z vpeljavo bloka `try-catch` v metodi `compute()` se izjema ustrezno ujame, v Logcat se zabeleži napaka, uporabniku pa se prikaže obvestilo (`Toast`) in besedilo `Error` v izhodnem polju.

---

## 8. Dodatna analiza: deljenje z nič in decimalne vrednosti

* **Deljenje z 0:** V Javi pri tipu `double` deljenje z 0 ne povzroči sesutja (`ArithmeticException`), temveč vrne posebno vrednost `Infinity` (oz. `NaN` pri `0.0 / 0.0`).
* **Decimalne vrednosti:** Pri vnosu števil z več decimalnimi mesti (npr. `1.6753456` in `0.1`) lahko pride do majhnih odstopanj zaradi natančnosti plavajoče vejice (`floating-point precision` v IEEE 754).

---

## 9. Vprašanja za preverjanje znanja

1. **Kakšna je razlika med običajnim zagonom (Run) in zagonom v načinu Debug?**  
   *Run* zažene aplikacijo v običajnem načinu, medtem ko *Debug* omogoča priklop razhroščevalnika, ustavljanje na prekinitvenih točkah, pregled sklada in spreminjanje stanja.
2. **Kaj je prekinitvena točka in v katerem delu urejevalnika jo nastavite?**  
   *Breakpoint* je označeno mesto v kodi za prekinitev izvajanja, nastavi pa se na sivem robu (gutter) ob vrstici kode.
3. **Kateri ukaz uporabite, če želite vstopiti v getOperand(), in kateri, če je ne želite odpreti?**  
   Za vstop uporabimo *Step Into* (F7), za preskok pa *Step Over* (F8).
4. **Kaj prikazuje Frames in kako vam pomaga ugotoviti pot klicev do napake?**  
   Prikazuje sklad klicev (call stack) aktivne niti in zaporedje klicanih metod, kar razkriva pot izvajanja do trenutne vrstice.
5. **Kaj prikazuje Variables in kaj omogoča Watches?**  
   *Variables* prikazuje lokalne spremenljivke v trenutnem obsegu, *Watches* pa omogoča stalno opazovanje določenih izrazov.
6. **Kako deluje pogoj (operandOne == 42) || (operandTwo == 42)?**  
   Preverja, ali je vsaj eden od operandov enak 42 (logični OR).
7. **Kako lahko med razhroščevanjem spremenite vrednost spremenljivke brez spremembe vhodnega polja?**  
   V pogledu *Variables* z desnim klikom in izbiro *Set Value* (ali tipko F2).
8. **Za kaj uporabite Evaluate Expression in kakšna je nevarnost klicanja metod s stranskimi učinki?**  
   Za izračun poljubnih izrazov med ustavljenim stanjem. Metode s stranskimi učinki lahko spremenijo stanje aplikacije in vplivajo na nadaljnje izvajanje.
9. **Zakaj pretvorba praznega niza v število lahko povzroči NumberFormatException?**  
   Ker metode tipa `Double.valueOf()` pričakujejo veljaven številski format in ne znajo pretvoriti praznega niza.
10. **Kakšno je vedenje deljenja z 0 pri tipu double in zakaj se lahko razlikuje od celoštevilskega deljenja?**  
    Pri `double` vrne `Infinity` namesto sesutja, medtem ko celoštevilsko deljenje (`int`) vrže `ArithmeticException`.
