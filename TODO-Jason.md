# TODO für Jason

- [ ] **CI aktivieren (optional):** Ein Workflow `.github/workflows/build.yml` mit `actions/setup-java` (Java 21) und `./gradlew build`
      würde die Tests bei jedem PR laufen lassen. Die claude-box kann Workflows nur mit einem Token mit `workflow`-Scope pushen –
      entweder Token erweitern oder die Datei selbst anlegen.
- [ ] **Eclipse-Projektdateien:** behalten (dann committen wie bisher) oder in `.gitignore` aufnehmen? Kurze Entscheidung reicht.
- [ ] `Planet.isCloserToSunThan` wurde korrigiert (Vergleich war umgedreht). Falls die Lösung schon eingereicht ist: nur zur Info.
