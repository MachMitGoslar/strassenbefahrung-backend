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
public class GetPictures {
    @GetMapping("/getPictures")
    public ArrayList<String> getPictures(@RequestParam(name = "id") int id, @RequestParam(name="selected")String selectedMap) {
        ArrayList<String> links= new ArrayList<>();
        String csvFile = "C:\\Users\\nantke\\Documents\\MyProjects\\vialytic-umap-server\\src\\main\\java\\goslar\\betriebshof\\vialyticumapserver\\data\\csvFiles\\"+selectedMap+".csv" ;
        CSVReader reader = null;
        try {
            reader = new CSVReader(new FileReader(csvFile));
            String[] line;
            while ((line = reader.readNext()) != null) {
                // Auslesen der Zeilen und Ausgabe der Daten
                int pictureId= Integer.parseInt(line[0].split(";")[0]);
                if(pictureId<=id+100 && pictureId>= id){
                    links.addFirst(line[0].split(";")[6]);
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
        return links ;
    }
}

