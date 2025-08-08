package goslar.betriebshof.vialyticumapserver.controller;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

@RestController
public class GetInfo {

    @GetMapping("/api/getInfo")
    public String[] getPictures(@RequestParam(name = "url") String link,
                                @RequestParam(name = "selected") String selectedMap) {

        String resourcePath = String.format("csvFiles/%s.csv", selectedMap);

        try (
                InputStream input = getClass().getClassLoader().getResourceAsStream(resourcePath);
                InputStreamReader streamReader = new InputStreamReader(input, StandardCharsets.UTF_8);
                CSVReader reader = new CSVReader(streamReader)
        ) {
            if (input == null) {
                throw new FileNotFoundException("Resource '" + resourcePath + "' not found");
            }

            String[] line;
            while ((line = reader.readNext()) != null) {
                String[] parts = line[0].split(";");
                if (parts.length > 3 && Objects.equals(parts[3], link)) {
                    return parts;
                }
            }

        } catch (IOException | CsvValidationException e) {
            e.printStackTrace();
            // Logging oder Fehlerbehandlung
        }

        return new String[0];
    }
}
