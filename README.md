
# InTrack – Opgaver, Vaner & Lommepenge

**InTrack** er en alt-i-én manager der kombinerer opgaver, vaner og økonomi.  
Appen hjælper brugeren med at holde styr på daglige opgaver, vane-streaks og belønninger i form af lommepenge.

---

## Planlægningsproces & Design

Udviklingen af **InTrack** startede med en planlægningsfase, hvor fokus var på målgruppen (børn og unge) samt behovet for en enkel og overskuelig løsning til opgaver, vaner og lommepenge.  
Som udgangspunkt blev der udarbejdet en **interaktiv mockup i Figma**, som definerede appens struktur, navigation og visuelle udtryk.

Mockuppen fungerede som designgrundlag under hele udviklingsprocessen og gjorde det muligt at:
- planlægge navigation og brugerflow tidligt  
- afprøve layout og funktionalitet visuelt  
- sikre sammenhæng mellem design og den endelige Android-implementering  

🎥 **Figma mockup (screen recording):**  



![InTrack Mockup](app/intrack_mockup.gif)

Den færdige app er implementeret med udgangspunkt i denne mockup og justeret løbende ud fra tekniske og funktionelle krav.


## 1. Intro & Overordnet Struktur

**Mål**  
En samlet app til at styre opgaver, vaner og økonomi på en enkel og overskuelig måde.

**Arkitektur**
- Single Activity (`MainActivity`) med **BottomNavigationView** til at skifte mellem tre hovedområder:
  - Opgaver  
  - Vaner  
  - Lommepenge
- **Fragments** (fx `TaskFragment`, `HabitsFragment`) giver modulær struktur og hurtig opdatering af kun den relevante del af UI’en.

**Navigation**
- **ViewPager2** kombineret med **FragmentStateAdapter** gør det muligt at swipe mellem fx *“Aktive”* og *“Afsluttede”* opgaver.


---

## 2. Tekniske Features

### A) ToDo-modul (Opgaver)
- Hver opgave er et objekt med **titel, dato og status**.
- `TaskAdapter` binder data til et **CardView**.
- Klik på check-ikonet flytter opgaven mellem **aktive** og **afsluttede** lister.

### B) Habit Tracking (Vaner)
- Hver vane tracker **frekvens og streaks**.
- `HabitAdapter` holder styr på, om vanen er udført i dag.
- Visualisering med ikoner, fx 🔥 for streaks og check-ikoner for fuldførelse.

### C) Lommepenge (Økonomi)
- Systemet overvåger **transaktioner**.
- Når en opgave markeres som ✅, tilføjes et beløb til saldoen.
- Alle transaktioner logges med **dato og beskrivelse**, så brugeren kan følge optjening og forbrug.


---

## 3. Data & Lagring

**TaskStorage (JSON)**  
En enkel lagringsløsning med **Gson** og **SharedPreferences** i stedet for en fuld database.

**Gem / Indlæs**
- Ved ændringer (ny opgave, sletning, gennemført vane) gemmes hele listen som en JSON-streng.
- Ved opstart genopbygges listerne fra JSON-data, så information bevares ved genstart.


---

## 4. Refleksion & Fremtidig Udvikling

- **SQLite / Room Database**  
  Mere effektiv til større datamængder, fx flere måneders lommepenge-historik.
- **LiveData & ViewModel**  
  Automatisk UI-opdatering uden manuel refresh.
- **Bedre statistik**  
  Grafer over de sidste 30 dage for bedre indsigt i vaner.

---

## 5. Installation & Brug

Clone projektet:
```bash
git clone https://github.com/DIT_BRUGERNAVN/intrack.git
