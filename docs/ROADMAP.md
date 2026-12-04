# Roadmap / Ideen

Lose Sammlung, sortiert nach Nutzen für das Lernen.

## Beobachtungen im Code (bewusst nicht geändert)

Das sind Grenzfälle, die in der Aufgabenstellung vermutlich nicht verlangt sind. Gute Übung, sie selbst zu lösen:

- `EA1.MagicNumber.collatzSteps(n)` läuft für `n <= 0` endlos (0 bleibt 0, negative Zahlen landen in einem Zyklus).
  Idee: `IllegalArgumentException` werfen. Für große `n` kann `x * 3 + 1` außerdem überlaufen (`long` nutzen).
- `EA5.FunctionOperator.operate` terminiert nie, wenn die Funktion den Zielwert nicht trifft.
  Idee: Obergrenze an Schritten als Parameter.
- `EA4.Rot13Filter` verschiebt nur Großbuchstaben. In der Kette steht `GrossBuchstabenFilter` davor, deshalb passt es dort;
  allein benutzt bleiben Kleinbuchstaben unverändert.
- `EA1.ControlStructure`: Betrag von `Integer.MIN_VALUE` läuft über (steht schon als Kommentar drin) – `Math.absExact` würde das melden.
- `EA5.EggTimerModel.getElapsedPart()` liefert bei `totalTimeInSeconds == 0` `NaN`/`Infinity`.

## Nächste Schritte

1. Neue Aufgaben gleich mit JUnit-Test unter `app/src/test` anlegen (Beispiele in `EA1`–`EA5`).
2. CI: GitHub-Actions-Workflow mit `./gradlew build` (braucht einen Token mit `workflow`-Scope, siehe TODO-Jason.md).
3. Leere Platzhalter aufräumen oder füllen: `org/example/Task`, `org/example/kata/katas.java`, `EA5/App.java`.
4. Eclipse-Dateien (`.project`, `.classpath`, `.settings/`) entweder bewusst behalten oder ignorieren – Gradle braucht sie nicht.
