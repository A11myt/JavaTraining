# JavaTraining

Übungsrepo für Java: Lösungen zu den Einsendeaufgaben (EA1–EA5) plus kleine Experimente.
Gradle-Projekt mit Java-21-Toolchain, Tests mit JUnit 5.

## Inhalt

| Paket | Thema | Wichtige Klassen |
|---|---|---|
| `org.EA1` | Kontrollstrukturen, Exceptions, Arrays | `ControlStructure`, `CaseDiffer`, `MagicNumber` (Collatz), `GameOfLife` |
| `org.EA2` | Eigene Datenstrukturen, Interfaces | `Stack` (verkettet), `BinaryTree` (int), `HagenGames`/`Playable` |
| `org.EA3` | Vererbung, Enums, Arrays | `ListWithInternalArray`, `Stapel`, `Planet`, `Tier`-Hierarchie |
| `org.EA4` | Generics, Streams/Decorator, Serialisierung | `BinaryTree<T>`, `CharEingabeStrom` + Filter (`UmlautSz`, `GrossBuchstaben`, `Rot13`), `SerialisierungTest` |
| `org.EA5` | Funktionale Interfaces, Lambdas, MVC, Swing | `FunctionOperator`, `EggTimer*` (MVC-Eieruhr), `EventBasedTimer` |

Klassen mit Namen `…Test` unter `src/main` sind **Demo-Programme mit `main`** aus den Aufgaben.
Die automatischen JUnit-Tests liegen unter `app/src/test` und heißen `…Tests`.
Aufgaben, die ihr Ergebnis nur auf der Konsole ausgeben, werden mit `org.testutil.Konsole`
geprüft (fängt `System.out` ab), z. B. `ExceptionHandlingTests` oder `AufloesungTests`.
So sind auch die Antworten zu den Überladungs-Rätseln (`EA3/Test`, `EA4/Aufloesung`) abgesichert.

## Bauen und testen

```bash
./gradlew build   # kompiliert und führt alle JUnit-Tests aus
./gradlew test    # nur Tests
```

## Programme starten

`./gradlew run` startet `org.EA1.App` (in `app/build.gradle.kts` als `mainClass` eingetragen).
Jede andere Klasse mit `main` lässt sich nach dem Bauen direkt starten:

```bash
./gradlew classes
java -cp app/build/classes/java/main org.EA1.MagicNumber 27
java -cp app/build/classes/java/main org.EA2.StackTest
java -cp app/build/classes/java/main org.EA5.MVCEggTimerMain   # braucht ein Display
```

`org.EA4.Rot13FileTest` liest `testin.txt` aus dem aktuellen Verzeichnis
(die Datei liegt in `app/src/main/java/org/EA4/`). `SerialisierungTest` schreibt `foo1`/`foo2`
ins aktuelle Verzeichnis – beide Dateien sind per `.gitignore` ausgeschlossen.
