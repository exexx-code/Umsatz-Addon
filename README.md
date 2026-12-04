<p align="center"><img src="icon.png" width="128" alt="Umsatz-Addon Icon"></p>

<h1 align="center">Umsatz-Addon</h1>

<p align="center">
LabyMod-Addon für <b>Minecraft 1.8.9</b> auf <b>GrieferGames</b>.<br>
Zählt den Umsatz aller Spieler (auch <b>Bedrock/Handy</b>) und zeigt die Top 3 automatisch in Hologrammen auf deinem GS.
</p>

<p align="center">
<a href="../../releases/latest"><b>⬇️ Neueste Version herunterladen</b></a>
</p>

---

## Inhalt
1. [Was kann das Addon?](#was-kann-das-addon)
2. [Voraussetzungen](#voraussetzungen)
3. [Installation](#installation)
4. [Einrichten in 5 Schritten](#einrichten-in-5-schritten)
5. [Alle Befehle](#alle-befehle)
6. [Einstellungen im Menü](#einstellungen-im-menü)
7. [Platzhalter](#platzhalter)
8. [Bedrock-Spieler](#bedrock-spieler)
9. [Probleme lösen](#probleme-lösen)
10. [Selbst bauen](#selbst-bauen)

---

## Was kann das Addon?

| Funktion | Beschreibung |
|---|---|
| 💰 **Umsatz zählen** | Jeder Verkauf, den Velociraptor meldet, wird beim Spieler aufaddiert und gespeichert. |
| 🏆 **Umsatz-Hologramm** | Zeigt die Top 3 Spieler mit ihrem Umsatz. Aktualisiert sich bei jedem Verkauf von selbst. |
| 🎰 **Jackpot-Hologramm** | Zeigt für jeden Jackpot/Hauptgewinn: Preis, wie oft gekauft, letzter Käufer. |
| 📱 **Bedrock-Spieler** | Spieler ohne Java-Account werden genauso gezählt und angezeigt. |
| 💬 **Chat & Discord** | Optional eine Nachricht im Chat und/oder per Discord-Webhook, wenn ein Jackpot gekauft wird. |
| 📋 **`/umsatz`** | Top 10 und Gesamtumsatz direkt im Chat. |

Alle Daten liegen lokal auf deinem PC in `.minecraft/BemmeUtils/Holostats/data.json`.

---

## Voraussetzungen

- **Minecraft 1.8.9** mit **LabyMod 3**
- **Velociraptor** (Addon von ByteAndBit) muss installiert sein und laufen – von dort kommen die Verkäufe
- Ein **GS auf GrieferGames**, auf dem du Hologramme mit `/pholo` anlegen darfst

---

## Installation

1. Öffne die [neueste Version](../../releases/latest) und lade die Datei **`Umsatz-Addon-x.x.x.jar`** herunter.
2. Drücke `Windows-Taste + R`, gib das hier ein und drücke Enter:
   ```
   %appdata%\.minecraft\LabyMod\addons-1.8
   ```
3. **Lösche alte Versionen** (`HoloStats-….jar` oder ältere `Umsatz-Addon-….jar`) – sonst lädt LabyMod das Addon doppelt.
4. Ziehe die neue `.jar` in den Ordner.
5. Starte LabyMod mit **1.8.9**. Unter *LabyMod-Einstellungen → Addons* steht jetzt **Umsatz-Addon**.

---

## Einrichten in 5 Schritten

### 1. Hologramm-Text festlegen
Öffne *LabyMod-Einstellungen → Addons → Umsatz-Addon → Hologram Texte* und trage bei **Umsatz Hologram** ein, wie eine Zeile aussehen soll.

> ⚠️ Das Feld ist am Anfang **leer** – ohne Text bleibt das Hologramm leer.

Beispiel:
```
&6#{position} &e{player} &8» &a{wager}$
```
Ergibt im Spiel z. B.: `#1 Steve » 1.250.000$`

### 2. Hologramm auf dem GS anlegen
Lege auf deinem GS mit `/pholo` ein Hologramm mit **3 Zeilen** an (eine Zeile pro Platz). Merk dir seine **Nummer**, z. B. `1`.

### 3. Hologramm im Addon anmelden
```
/exestats holo create wager 1
```
`wager` = Umsatz-Hologramm, `1` = Nummer deines Hologramms.

### 4. Einmal neu laden
```
/exestats holo reload 1
```
Das Addon schreibt jetzt die aktuellen Top 3 hinein.

### 5. Fertig ✅
Ab jetzt aktualisiert sich das Hologramm bei jedem Verkauf automatisch. Mit `/umsatz` siehst du jederzeit die Top 10.

### Optional: Jackpot-Hologramm
```
/exestats jackpot add 1000000          → Jackpot mit Preis 1.000.000 anlegen
/exestats holo create jackpot 2        → Hologramm Nr. 2 als Jackpot-Holo anmelden
/exestats holo add 2 1 1000000         → Zeile 1 von Holo 2 zeigt diesen Jackpot
/exestats holo reload 2
```
Den Text dafür stellst du unter *Hologram Texte → Jackpot Hologram* ein.

---

## Alle Befehle

Die Befehle werden **nur vom Addon** gelesen und nicht an den Server geschickt.

### Umsatz
| Befehl | Was er macht |
|---|---|
| `/umsatz` | Top 10 + Gesamtumsatz aller Spieler |
| `/umsatz <Spieler>` | Umsatz eines Spielers |
| `/exestats umsatz info <Spieler>` | wie `/umsatz <Spieler>` |
| `/exestats umsatz edit <Spieler> <Summe>` | Umsatz eines Spielers von Hand setzen (z. B. zum Korrigieren) |

### Hologramme
| Befehl | Was er macht |
|---|---|
| `/exestats holo create <wager/jackpot> <Nr>` | Hologramm anmelden (`wager` = Umsatz, `jackpot` = Jackpot) |
| `/exestats holo add <Nr> <Zeile 1-3> <Jackpot-Preis>` | Jackpot in eine Zeile eines Jackpot-Holos setzen |
| `/exestats holo reload <Nr>` | Hologramm neu beschreiben |
| `/exestats holo remove <Nr>` | Hologramm abmelden |

### Jackpots
| Befehl | Was er macht |
|---|---|
| `/exestats jackpot add <Preis>` | Jackpot anlegen |
| `/exestats jackpot edit <Preis> <Anzahl> <Spieler>` | Anzahl Käufe und letzten Käufer setzen |
| `/exestats jackpot remove <Preis>` | Jackpot löschen |
| `/exestats jackpot list` | Alle Jackpots anzeigen |

`/exestats` ohne weitere Angabe zeigt diese Übersicht im Chat.

---

## Einstellungen im Menü

*LabyMod-Einstellungen → Addons → Umsatz-Addon*

| Bereich | Einstellung | Bedeutung |
|---|---|---|
| Hologram Texte | Umsatz Hologram | Text einer Zeile im Umsatz-Holo |
| Hologram Texte | Jackpot Hologram | Text einer Zeile im Jackpot-Holo |
| Nachrichten | Jackpot Chat / Jackpot Discord | Text, wenn ein Jackpot gekauft wird |
| Einstellungen | Jackpot Chat Nachricht | Chat-Nachricht an/aus |
| Einstellungen | Discord Chat Nachricht | Discord-Nachricht an/aus |
| Einstellungen | Discord Webhook | Webhook-Link deines Discord-Kanals |
| Einstellungen | … Minimum Summe | Nachricht erst ab diesem Jackpot-Wert |

---

## Platzhalter

Diese Platzhalter werden in den Texten automatisch ersetzt.

**Umsatz-Hologramm**
| Platzhalter | Wird zu |
|---|---|
| `{position}` | Platz im Ranking (1–3) |
| `{player}` | Spielername |
| `{wager}` | Umsatz des Spielers |

**Jackpot-Hologramm**
| Platzhalter | Wird zu |
|---|---|
| `{price}` | Wert des Jackpots |
| `{amount}` | Wie oft er gekauft wurde |
| `{player}` | Letzter Käufer |

**Chat- und Discord-Nachricht** – zusätzlich:
| Platzhalter | Wird zu |
|---|---|
| `{purchase_amount}` | Anzahl im letzten Kauf |
| `{total}` | Gesamtwert der Jackpots |

Farbcodes wie `&6` (gold), `&e` (gelb), `&a` (grün), `&l` (fett) kannst du in den Hologramm-Texten benutzen, soweit `/pholo` sie unterstützt.

---

## Bedrock-Spieler

Bedrock-Spieler (Handy, Konsole) haben oft keine Java-UUID. Das Addon speichert ihren Umsatz dann **unter ihrem Namen**. Sie erscheinen ganz normal im Hologramm und bei `/umsatz`.

Ältere Einträge, die durch diesen Fehler kaputt gespeichert waren, werden beim Start automatisch repariert.

---

## Probleme lösen

| Problem | Lösung |
|---|---|
| Addon taucht nicht in LabyMod auf | Liegt die `.jar` in `addons-1.8`? Startest du LabyMod mit 1.8.9? |
| Addon doppelt / komisches Verhalten | Alte `HoloStats-….jar` / ältere Versionen aus `addons-1.8` löschen |
| Hologramm bleibt leer | Text bei *Umsatz Hologram* eintragen, dann `/exestats holo reload <Nr>` |
| Hologramm aktualisiert sich nicht | Läuft Velociraptor? Stimmt die Holo-Nummer? |
| „Ein Holo mit diesem Namen existiert nicht“ | Erst `/exestats holo create …` ausführen |
| Umsatz eines Spielers falsch | Mit `/exestats umsatz edit <Spieler> <Summe>` korrigieren |

Bei anderen Fehlern: öffne ein [Issue](../../issues) und hänge `%appdata%\.minecraft\logs\latest.log` an.

---

## Selbst bauen

GitHub baut die `.jar` bei jedem Push automatisch und hängt sie als Release an (`.github/workflows/build.yml`).

Lokal: Java 21 + Gradle 9, dann
```
gradle build
```
Die fertige Datei liegt in `build/libs`.

---

## Credits & Lizenz

Basiert auf [HoloStats](https://github.com/BemmeUtils/HoloStats) von **Doppelbemme**. Erweitert von **exexx** (Bedrock-Spieler, `/umsatz`, neuer Build, eigenes Icon).

Lizenz: [GPL-3.0](LICENSE)
