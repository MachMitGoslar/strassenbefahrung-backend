package goslar.betriebshof.vialyticumapserver.controller;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

@RestController
public class GetPictures {

    @GetMapping("/api/getPictures")
    public ArrayList<String> getPictures(@RequestParam(name = "id") int id,
                                         @RequestParam(name = "selected") String selectedMap) {

        ArrayList<String> links = new ArrayList<>();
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
                int pictureId = Integer.parseInt(parts[0]);
                if (pictureId >= id && pictureId <= id + 100) {
                    if (parts.length > 3) {
                        links.add(parts[3]);
                    }
                }
            }

        } catch (IOException | CsvValidationException e) {
            e.printStackTrace();
            // optional: Logging / Fehlerbehandlung ergänzen
        }

        return links;
    }
}
