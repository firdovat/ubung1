package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        // JSON-Datei einlesen
        ObjectMapper mapper = new ObjectMapper();
        Map[] data = mapper.readValue(new File("mdb.json"), Map[].class);

        // Abgeordnete-Liste erstellen
        List<Abgeordneter> abgeordnete = new ArrayList<>();
        for (Map item : data) {
            String vorname = (String) item.get("vorname");
            String name = (String) item.get("name");
            String fraktion = findFraktion((List<String>) item.get("membership"));
            abgeordnete.add(new Abgeordneter(vorname, name, fraktion));
        }

        // Nach Fraktion gruppieren und nach Namen sortieren
        Map<String, List<Abgeordneter>> gruppiert = abgeordnete.stream()
                .collect(Collectors.groupingBy(Abgeordneter::getFraktion));

        // Ausgabe
        for (String fraktion : gruppiert.keySet()) {
            System.out.println("\n--- " + fraktion + " ---");
            gruppiert.get(fraktion).stream()
                    .sorted(Comparator.comparing(Abgeordneter::getName))
                    .forEach(System.out::println);
        }
    }

    // Fraktion aus Membership-Liste finden
    private static String findFraktion(List<String> membership) {
        for (String m : membership) {
            if (m.contains("Fraktion")) return m;
        }
        return "Fraktionslos";
    }
}