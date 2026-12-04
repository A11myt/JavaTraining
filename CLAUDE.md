# CLAUDE.md – JavaTraining

Jasons Java-Übungsrepo (Einsendeaufgaben EA1–EA5). Die Lösungen sind Lernstoff:
Kommentare und Erklärungen im Code stammen von Jason und bleiben erhalten.
Bei Bugs in Aufgabenlösungen: klein und nachvollziehbar fixen, eigener Commit, Test dazu.

## Struktur

- `app/src/main/java/org/EA<n>/` – Lösungen je Einsendeaufgabe. `…Test`-Klassen dort sind Demo-`main`s.
- `app/src/test/java/org/EA<n>/` – JUnit-5-Tests (`…Tests`, um Namenskonflikte mit den Demos zu vermeiden).
- Keine Build-Artefakte (`bin/`, `out/`, `*.class`) committen.

## Verify

```bash
./gradlew build --no-daemon
```

Muss mit `BUILD SUCCESSFUL` enden; Testergebnisse unter `app/build/reports/tests/test/index.html`.
Swing-Programme (`org.EA5.MVCEggTimerMain`) bei Bedarf mit `xvfb-run -a java -cp app/build/classes/java/main …` starten.
