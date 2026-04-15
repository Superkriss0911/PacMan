
Beskrivelse av appen:

Jeg har laget PacMan, eller rettere sagt starten på et PacMan spill.
Jeg har implementert kartet, likt som det originale kartet,
og jeg har implementert bevegelse og kollisjon av PacMan(spilleren).
Det er ingen spøkelser eller pellets å spise.
for å implementere lagring har jeg lagret PacMans posisjon,
men lagringen er skrevet såpass universalt at dette lett kan endres til å lagre highscore av hvor mange pellets man har spist senere.

Planen var å lage et komplett PacMan spill men å lære meg et nytt rammeverk tok lengre tid enn jeg trodde.
Jeg har lest en god del på nettet om PacMans originale implementasjon og etterhvert fant jeg denne linken:
https://web.archive.org/web/20180627050922/http://www.gamasutra.com/view/feature/3938/the_pacman_dossier.php?print=1
Spillet mitt er modellert rundt informasjonen fra dette dokumentet.

Jeg har en GridPane for kartet, og en vanlig Pane oppå for ting som beveger seg.
De beveger seg oppå og så regner ut posisjonen sin mot griden, for kollisjonsdeteksjon.
I tillegg har jeg enda en pane som lar meg skalere opp vinduet mitt,
slik at hvis man endrer størrelsen på skjermen så følger størrelsen på UI objekter med.

For å bevege på seg trykker man WASD, for de forskjellige retningene.
Inputs har en uendelig buffer så hvis man trykker en retning vil PacMan svinge den veien ved neste mulige anledning.
for å lagre og laste inn koordinatene til PacMan, trykk på knappene med musen!.







1. Arv blir dekket godt av prosjektet mitt her, jeg har en TileNode klasse som er superklassen til WallTile og OpenTile. (se diagram over)
ved videre utvikling kommer jeg til å også lage noe som TunnelTile, NoGhostTile, og GhostHomeTile. Som gjør dette til fint sted for arv.
Jeg har også arv, mellom PacMan og MoveableObject. Dette er så når jeg senere skal lage spøkelser, kan de bare arve fra moveable object,
og det eneste av logikk de trenger er å implementere en AI i den abstrakte Move() metoden, og noen getters og setters.

Jeg har brukt delegering, feks i Game som delegerer videre til metoder i PacMan som beveger seg selv.

Jeg har teknisk sett brukt obervatør observert, men jeg har brukt en innenbygd i javafx og ikke lagd en selv.
Under Controller, initialize(), platform.runlater, legger jeg til en listener på scene sin width og height property,
slik at når controller merker at det endrer seg kjører den automatisk skaleringskode, slik at bildet alltid skaleres opp til skjermen.



2. Interface har jeg ikke fått brukt, den originale tanken min var å ha det istedenfor arv for tiles, men jeg fant ut at arv passet bedre.
Jeg kunne ha puttet inn et interface som





spørsmål/ refleksjon

3. Hvordan forholder koden deres seg til Model-View-Controller-prinsippet? (Merk: det
er ikke nødvendig at koden er helt perfekt i forhold til Model-View-Controller
standarder. Det er mulig (og bra) å reflektere rundt svakheter i egen kode)

Jeg leste meg ikke godt nok opp på model - view - controller - prinsippet før jeg begynte å kode, og jeg hadde mange ideer til hvordan jeg skulle putte ting på skjermen.
hoved delen av det jeg endte opp med er at i fxml filen hadde jeg en stackpane rundt en gridpane og en vanlig pane.
Griden ble brukt til kartet og den vanlige pane-en ble brukt som et lag oppå for alt som skulle bevege seg.
Dette funker fint men problemet var løsningen jeg brukte for å putte ting inn i panes. Jeg lot TileNode (grunnklassen til kartnoder) arve fra rectangle,
og MoveableObject(grunnklassen til PacMan og spøkelser) arve fra imageview. Dette bryter jo direkte med MVC prinsippet,
og det er også en av grunnene til at jeg var så forvirret over hva controlleren egentlig skulle gjøre.
Når jeg gikk over oppgavebeskrivelsen litt grundigere senere, og leste meg opp på MVC fant jeg ut at det var feil, og flyttet alt dette over til kontrolleren min.
Dermed er løsningen jeg har nå metodene initializePacMan() og initializeBoard(), som lager visningsobjekter separat, og gir dem posisjonen og størrelsen til logikk objektene.
I ettertanke liker jeg denne løsningen bedre, pga koden min spesielt i logikk delen er mye ryddigere. og initialize loopen i controller klassen ser også mye bedre ut,
siden den bare kjører to metoder, opretter et game objekt og starter loopen

Etter jeg hadde gjort dette spurte jeg KI for å sjekke om det var noe jeg hadde glemt. Den svarte at et poeng med MVC prinsippet er at du kan bytte ut JavaFX frameworket med
hva som helst annet, feks hvis du vil gjøre det om til en web app eller en Android app. Derfor må alt av javaFX elementer ut av logikken min for å følge prinsippet ordentlig.
Den ene tingen jeg hadde igjen i min kode var javaFXs Keycode klasse, hvor jeg sendte keycoden inn i pacman objektet og lagra den der, 
for at den skulle vite hvilken retning den skulle gå i. KI sa jeg burde bruke en enum, så jeg fant noe info om det på w3Schools (https://www.w3schools.com/java/java_enums.asp)
og lagde Direction.java. Deretter oversatte jeg fra Keycode til Direction i controlleren, og sendte det inn i PacMan objektet.

Det vil si at nå (tror jeg) jeg har fulgt MVC prinsippet helt, siden ingen av controller klassene trenger å importere noe av JavaFX.

(hvis jeg trenger flere ord skrive om lite logikk i controller klassen)

4. 
Mye av min testing har foregått ved å kjøre programmet, feks testing av PacMan styring og kollisjon.
Det er en veldig lettvint metode å teste surface levels når det kommer til spill,
men for å være helt sikkert på at ting funker som det skal er det også lurt å skrive noen tester og se på de nøyaktige tallene.
Jeg har for det meste sjekket ting som bruker Double, i og med at det er der jeg er mest redd for at feil skal skje.
Akuratt nå kjører PacMan med 1 piksel per sekund noe som gjør det lettere med feil i den forstand.
Hvis du endrer pacMans fart til et kommatall vil det ende opp med feil etterhvert, jeg har en løsning for dette som jeg ikke har rukket å implementere enda.
Når PacMan svinger i den nye buffermetoden jeg skal lage, så skal den også sentrere han i forhold  til cellene.
Dette gjør at koordinatene hans blir satt til hele tall hver gang han svinger, noe jeg tror vil ihvertfall delvis løse problemet.





KI deklarasjon/refleksjons del

Jeg har brukt KI et par steder under utvikling av programmet mitt.
Jeg har generelt sett brukt det til debugging hvis jeg har stått fast, som er et par ganger iløpet av prosjektet.
Når jeg lagde oppskalering av skjermen, kom KI med løsningen at jeg måtte legge en group imellom min skaleringspane og stackpane.
Ellers har jeg bare brukt den til en annen ting, som jeg synes har vært den beste bruken av KI jeg har gjort før. 
Når jeg lagde kartet til banen, fant jeg fram det originale kartet og begynte å skrive 0 for vegg og 1 for steder PacMan kunne gå i en stor array.
Etter 5 linjer innså jeg at dette kjapt kunne ta meg 20 min å skrive manuelt, så jeg limte inn den delen jeg hadde lagd ferdig, pluss det originale PacMan kartet i bildeform.
KI lagde resten av av array-en for meg, og jeg dobbeltsjekket det og det virka som alt stemte perfekt
Jeg fjerna tunell utgangene på høyre og venstre side i og med at jeg ikke rakk å lage tunnellen, men bortsett fra det er kartet transkribert (hvis det er riktig ord?) av KI.

Når jeg bruker KI bruker jeg bare google sin Gemini, den som popper opp by default når du søker på google.
Det er fordi såvidt jeg vet er den en av de beste, og du kan spørre så mange ganger du vil.
Siden jeg ikke bruker KI til å straight up programmere for meg, ser jeg ingen grunn til å trenge den aller beste og nyeste.
Jeg synes personlig det å kode og løse problemer er veldig gøy, og i tillegg studerer jeg for å lære.
Hvis jeg hadde brukt KI til å kode for meg så hadde jeg hverken lært så mye eller hatt det like gøy.

Jeg fikk desverre problemer med at pcen min ikke kunne kjøre java kode de to første ukene av dette prosjektet,
som er hvorfor jeg ikke har rukket å fullføre det. Jeg planlegger og fullføre det i sommerferien, siden det var veldig gøy å lage.

En ekstra ide jeg har i tillegg til hovedspillet er å se om jeg kan legge til integrasjon for denne: https://www.google.com/url?sa=t&source=web&rct=j&url=https%3A%2F%2Fwww.maxgaming.no%2Fno%2Fps5-fightstick-arcade%2Ffighting-stick-til-playstation-5-arcade-stick&ved=0CBYQjRxqFwoTCJCSupTY4JMDFQAAAAAdAAAAABAI&opi=89978449

Jeg eier en sånn, og da kan spillet spilles som originalt med en arkade stick, som hadde vært gøy.