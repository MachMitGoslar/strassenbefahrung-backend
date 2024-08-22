package goslar.betriebshof.vialyticumapserver.controller;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

@RestController
public class GetInfo {
    @GetMapping("/getInfo")
    public String[] getPictures(@RequestParam(name = "url") String link, @RequestParam(name="selected")String selectedMap) {
        String[] pictureInfo;
        String csvFile = "src/main/java/goslar/betriebshof/vialyticumapserver/data/csvFiles/"+selectedMap+".csv";
        CSVReader reader = null;
        try {
            reader = new CSVReader(new FileReader(csvFile));
            String[] line;
            while ((line = reader.readNext()) != null) {
                // Auslesen der Zeilen und Ausgabe der Daten
                String pictureLink= line[0].split(";")[6];
                if (Objects.equals(pictureLink, link)){
                    pictureInfo=(line[0].split(";"));
                    return pictureInfo;
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (CsvValidationException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return new String[0];
    }
}

