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

### Technische Anforderungen

- Java 25
- Maven
- Test-Driven Development (Red–Green–Refactor)
- JUnit 6
- Implementierung mittels Arrays und Schleifen, zunächst ohne reguläre Ausdrücke
- Continuous Integration mittels GitHub Actions
