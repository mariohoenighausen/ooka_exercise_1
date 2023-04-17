# Lösung zu Übung 1 des Moduls OOKA der Hochschule Bonn-Rhein-Sieg

## Aufgabe 1

### FA0
Zur Implementierung von Ports kann das Proxy-Design-Pattern verwendet werden.
Dies setzt die Implementierung eines Interfaces von einem internen Subjekt, als auch eines nach außen hin öffentlich zugänglichen Proxies voraus.
Die „Inputs“ des Systems werden hierbei nicht, wie beim Adapter-Pattern modifiziert bzw. angepasst, sondern nur an das Subjekt weitergeleitet.

### FA1:

Frage-1: Muss das Interface Hotelsuche ggf. noch um weitere Methoden erweitert werden?
Antwort: Das Interface Hotelsuche sollte mindestens um eine „closeSession“-Methode erweitert werden 
(weitere Änderungen siehe [Neues komponenten-Diagramm](./diagrams/buchungssystem-component-diagramm.drawio.svg))

Frage-2: Gibt es eine dedizierte Reihenfolge beim Aufruf der Methoden des Interfaces?
Antwort: Die Methoden „OpenSession“, als auch „CloseSession“ sollten in Reihe aufgerufen werden.

### FA2:
Frage-1: Ist die Schnittstelle Caching hinreichend modelliert oder fehlen auch hier Methoden?
Antwort: Die Schnittstelle Caching sollte mindestens eine Methode zum Entnehmen von Hotel-Objekten ergänzt werden
(weitere Änderungen siehe [Neues komponenten-Diagramm](./diagrams/buchungssystem-component-diagramm.drawio.svg)).

### FA6:
Frage: Eine häufige Forderung an Komponentenmodellen ist die Navigation über vorhandene Schnittstellen einer Komponente (vgl. Kapitel 2, Folie 23). 
        Wie könnte so ein einfacher Navigationsmechanismus aussehen? 
Antwort: Die Navigation könnte über eine Fassade ermöglicht werden, welche die beiden Schnittstellen anbietet
(siehe [ProvidedInterfaceFacade](./src/main/java/org/bonn/ooka/buchungssystem/ss2022/ProvidedInterfaceFacade.java))

### R1

Frage: Betrachten sie auch das Komponenten-Diagramm: Um welche externe Komponente könnte man dieses erweitern? 
Antwort: Um einen Port für die Logging-Querschnittsfunktionalität.

[Neues komponenten-Diagramm](./diagrams/buchungssystem-component-diagramm.drawio.svg)

[Neues komponenten-Diagramm mit Paketen](./diagrams/buchungssystem-component-diagramm-with-packages.drawio.svg)