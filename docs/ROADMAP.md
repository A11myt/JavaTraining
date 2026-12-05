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
- `EA5.EventBasedTimer`: nach `stop()` kann derselbe Timer nicht erneut gestartet werden
  (`java.util.Timer.cancel()` ist endgültig, `start()` wirft dann `IllegalStateException`).
  Idee: in `start()` bei Bedarf einen neuen `Timer` anlegen. Außerdem hält der Timer-Thread die JVM am Leben,
  bis `stop()` aufgerufen wird (`new Timer(true)` wäre ein Daemon-Thread).
- `EA3.AnimalInformationSystem.main` ist komplett auskommentiert und tut nichts.
- `EA1.CaseDiffer` und `EA3.AnimalInformationSystem` werfen ohne Argument eine `ArrayIndexOutOfBoundsException`.

## Testabdeckung

Getestet (JUnit, `app/src/test`): alle Aufgaben aus EA1–EA5 mit Logik oder Konsolenausgabe.
Noch ohne Test: die Swing-Teile (`EggTimerCanvas`, `EggTimerController`, `MVCEggTimerMain`),
`SerialisierungTest`/`Rot13FileTest` (arbeiten mit Dateien im aktuellen Verzeichnis) und `org.example`.
Ideen: Serialisierung mit `@TempDir` testen; den Controller mit einem Fake-Timer testen.

## Nächste Schritte

1. Neue Aufgaben gleich mit JUnit-Test unter `app/src/test` anlegen (Beispiele in `EA1`–`EA5`;
   für reine Konsolenprogramme `org.testutil.Konsole.ausgabeVon(...)` nutzen).
2. CI: GitHub-Actions-Workflow mit `./gradlew build` (braucht einen Token mit `workflow`-Scope, siehe TODO-Jason.md).
3. Leere Platzhalter aufräumen oder füllen: `org/example/Task`, `org/example/kata/katas.java`, `EA5/App.java`.
4. Eclipse-Dateien (`.project`, `.classpath`, `.settings/`) entweder bewusst behalten oder ignorieren – Gradle braucht sie nicht.
