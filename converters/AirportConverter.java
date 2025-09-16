package converters;

import java.util.List;
import java.util.Map;

import io.FileManager;

public class AirportConverter {
    private final String AIRPORT_LOOKUP_PATH = "./resources/airport-lookup.csv";
    private final String AIRPORT_NAME = "name";
    private final String MUNICIPALITY = "municipality";
    private final String ICAO_CODE = "icao_code";
    private final String IATA_CODE = "iata_code";

    private FileManager lookupFile;
    private List<Map<String, String>> airportList;
    private String input;

    public AirportConverter() {
        this.lookupFile = new FileManager(AIRPORT_LOOKUP_PATH);
        this.airportList = this.lookupFile.readCSVFile();

        // TODO: TEMP INPUT TESTING
        this.input = "#EDW";
    }

    public String getIataName() {
        String result = "ERROR: Airport IATA code not found!";
        for(Map<String, String> row : this.airportList) {
            if(row.get(IATA_CODE).equals(this.input)) {
                result = row.get(AIRPORT_NAME);
            }
        }

        return result;
    }

    public String getIcaoName() {
        String result = "ERROR: Airport ICAO code not found!";
        for(Map<String, String> row : this.airportList) {
            if(row.get(ICAO_CODE).equals(this.input)) {
                result = row.get(AIRPORT_NAME);
            }
        }

        return result;
    }

    public void getAirportCodeEncoding() {
        String regexICAO = "#{2}[A-Z]{4}";
        String regexIATA = "#{1}[A-Z]{3}";

        if(this.input.matches(regexICAO)) {
            System.out.println(ICAO_CODE);
        } else if(this.input.matches(regexIATA)) {
            System.out.println(IATA_CODE);
        }
    }
}