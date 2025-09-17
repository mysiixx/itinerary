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

    public AirportConverter() {
        this.lookupFile = new FileManager(AIRPORT_LOOKUP_PATH);
        this.airportList = this.lookupFile.readCSVFile();
    }

    public String getIataName(String inputCode) {
        String result = "ERROR: Airport IATA code not found!";
        for(Map<String, String> row : this.airportList) {
            if(row.get(IATA_CODE).equals(inputCode)) {
                result = row.get(AIRPORT_NAME);
            }
        }

        return result;
    }

    public String getIcaoName(String inputCode) {
        String result = "ERROR: Airport ICAO code not found!";
        for(Map<String, String> row : this.airportList) {
            if(row.get(ICAO_CODE).equals(inputCode)) {
                result = row.get(AIRPORT_NAME);
            }
        }

        return result;
    }

    public String getCodeType(String inputCode) {
        String regexICAO = "#{2}[A-Z]{4}";
        String regexIATA = "#{1}[A-Z]{3}";
        String result = "ERROR: Code type not found";

        if(inputCode.matches(regexICAO)) {
            result = ICAO_CODE;
        } else if(inputCode.matches(regexIATA)) {
            result = IATA_CODE;
        }

        return result;
    }
}