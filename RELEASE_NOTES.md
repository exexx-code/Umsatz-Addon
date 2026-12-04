## Umsatz-Addon 2.3.4

**Neu: eigenes Icon** – ein Grundstück mit Haus und Gold-Münze statt dem Sandwich.

**Neu: eigener Name.** In LabyMod heißt das Addon jetzt „Umsatz-Addon“ von exexx (basiert auf HoloStats von Doppelbemme).

**Neu: Bedrock-Spieler werden im Umsatz mitgezählt.**

- Hat ein Spieler keine Java-UUID (Bedrock/Handy), wird sein Umsatz unter seinem Namen gespeichert und erscheint normal in den Umsatz-Hologrammen.
- Vorher wurde so ein Eintrag mit leerer UUID gespeichert. Danach brach das Ranking ab, und kein Umsatz-Holo wurde mehr aktualisiert. Solche alten Einträge in `data.json` werden beim Start automatisch repariert.
- `/exestats umsatz info <Name>` und `/exestats umsatz edit <Name> <Betrag>` funktionieren jetzt auch für Bedrock-Namen.

**Neu: Befehl `/umsatz`**
- `/umsatz` zeigt die Top 10 und den Gesamtumsatz aller Spieler.
- `/umsatz <Spieler>` zeigt den Umsatz eines Spielers (auch Bedrock).
- Der Befehl wird nur vom Addon gelesen und nicht an den Server geschickt.

**Geändert: `/ggstats` heißt jetzt `/exestats`**
- Alle Unterbefehle bleiben gleich, z. B. `/exestats holo reload <Holo-Name>`.

**Installation:** `Umsatz-Addon-2.3.4.jar` nach `%appdata%\.minecraft\LabyMod\addons-1.8` kopieren und die alte HoloStats- bzw. Umsatz-Addon-.jar dort löschen (sonst lädt das Addon doppelt).
