# VetClinic
### Projektbeskrivning
I den här uppgiften har jag skapat en relationsdatabas för en veterinärklinik med MySQL, Docker och Java. Databasen innehåller tre huvudtabeller: `owner`, `pet` och `visit`.
Syftet är att strukturera informationen, minska upprepning av data och säkerställa dataintegritet.

## Del A – Normalisering
**1. Upprepning av data**
I den ursprungliga tabellen upprepas ägarnas namn och telefonnummer när de har flera djur eller besök. Detta kan leda till uppdateringsanomali, exempelvis om en ägare byter telefonnummer men bara vissa rader uppdateras.
Genom att dela upp informationen i separata tabeller minskar upprepningen.

**2–3. Databas och tabeller**

Jag skapade databasen `vetclinic` med tabellerna `owner`, `pet` och `visit`. Tabellerna använder primärnycklar med AUTO_INCREMENT och främmande nycklar för att koppla ihop informationen.
All data från ursprungstabellen har lagts in med INSERT. Jag har även lagt till mig själv och ett eget djur.
Radantal kontrolleras med `SELECT COUNT(*)`:
- Owner: [antal]
- Pet: [antal]
- Visit: [antal]

## Del B – Dataintegritet
**4. Begränsningar**
Jag har lagt till följande regler:
- `pet.name` använder NOT NULL.
- `owner.phone` använder UNIQUE.
- `visit.fee` använder CHECK för att säkerställa att avgiften är minst 0.
**5. Test av begränsningar**
Jag testade att lägga in information som bryter mot reglerna:
- FOREIGN KEY: Försökte använda ett owner_id som inte finns.
- CHECK: Försökte lägga in en negativ avgift.
Databasen nekade insättningarna eftersom de bryter mot begränsningarna.
**Faktiska felmeddelanden:** Se SQL-filens kommentarer/resultat.
**6. Transaktion**
Jag skapade en transaktion som lägger till en ny ägare med INSERT och flyttar ett befintligt djur till den nya ägaren med UPDATE. Transaktionen avslutas med COMMIT för att spara ändringarna.

## Del C – Java mot databasen
**7. JDBC och JPA/Hibernate**
Jag skapade två lösningar för att lista alla djur från databasen.
- JDBC använder SQL-frågor som skrivs manuellt.
- JPA/Hibernate använder Java-entiteter och genererar SQL automatiskt.

Jag aktiverade SQL-loggning i JPA för att kunna se vilka SQL-frågor Hibernate utför.
Den största skillnaden är att JDBC ger mer direkt kontroll över SQL-frågorna, medan JPA/Hibernate gör det möjligt att arbeta mer med Java-objekt.
**8. Säker sökning med JDBC**
Jag skapade metoden `findPetsByName(String name)` för att söka efter djur med namn.
Jag använder `PreparedStatement` i stället för String concatenation för att förhindra SQL-injektion. Jag använder även try-with-resources för att automatiskt stänga resurser.

## Del D – Fördjupning (VG)
**9. Separat species-tabell**
Jag skapade en separat tabell `species` och ersatte artnamnet i `pet` med en främmande nyckel (`species_id`).
Befintliga arter flyttades över med INSERT ... SELECT och UPDATE.
Detta förhindrar uppdateringsanomali eftersom varje art nu lagras på ett enda ställe.
**10. När kan man välja att inte normalisera?**
Man kan medvetet välja denormalisering när man exempelvis bygger en rapporteringsdatabas där information ofta hämtas från flera tabeller. Genom att samla viss information kan man minska antalet JOIN-operationer och göra läsningen snabbare. Nackdelen är att information kan behöva uppdateras på flera ställen.

## Säkerhet och konfiguration
Databasens lösenord hanteras med miljövariabler i en lokal `.env`-fil i stället för att skrivas direkt i konfigurationsfiler eller Java-kod. Filen är exkluderad från Git med `.gitignore`.

