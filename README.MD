# Passwortvalidierung

## Password Policy

Ein Passwort ist gültig, wenn es alle folgenden Kriterien erfüllt:

- Mindestens 8 Zeichen
- Mindestens eine Ziffer (0–9)
- Mindestens einen Großbuchstaben (A–Z)
- Mindestens einen Kleinbuchstaben (a–z)
- Kein Eintrag in der internen Liste häufiger Passwörter (z. B. `Password123`, `Qwerty123`, `Admin123`)

### Bonus-Kriterien

- Mindestens ein Sonderzeichen aus der erlaubten Menge: `!@#$%^&*()-_+=?`
- Die Sonderzeichenprüfung kann beim Programmstart optional aktiviert werden.
- Passwort-Generator mit SecureRandom.
- Frei wählbare Passwortlänge (mindestens 8 Zeichen).
- Generierte Passwörter erfüllen sämtliche Passwortregeln inklusive Sonderzeichen.
- Parametrisierte JUnit-Tests mit `@ParameterizedTest` und `@ValueSource`.
- Detaillierte Validierung mittels `ValidationResult`.
- Ausgabe aller verletzten Passwortregeln in der Konsolenanwendung.
- Prüfung einer frei wählbaren Mindestanzahl von Zeichengruppen (1–4).
- Manuelles Kompilieren und Ausführen ohne Maven erfolgreich getestet.

### Technische Anforderungen

- Java 25
- Maven
- Test-Driven Development (Red–Green–Refactor)
- JUnit 5
- Implementierung mittels Arrays und Schleifen, zunächst ohne reguläre Ausdrücke
- Continuous Integration mittels GitHub Actions

## Build

Vollständiger Build inklusive Tests:

```bash
mvn clean verify
```

JAR-Datei erstellen:

```bash
mvn package
```

Die erzeugte JAR-Datei befindet sich unter `target/*.jar`.

## Programmstart

```bash
mvn compile
java -cp target/classes org.example.Main
```

## Tests

    mvn test

## Continuous Integration

[![CI](https://github.com/ShaRe89/Passwortvalidierung/actions/workflows/ci.yml/badge.svg)](https://github.com/ShaRe89/Passwortvalidierung/actions/workflows/ci.yml)
