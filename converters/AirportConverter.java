package converters;

import java.util.List;
import java.util.Map;

import io.FileManager;

public class AirportConverter {
    private final String AIRPORT_LOOKUP_PATH = "./resources/airport-lookup.csv";
    private final String AIRPORT_NAME = "name";
    private final String MUNICIPALITY = "municipality";
    private final String regexICAO = "#{2}[A-Z]{4}";
    private final String regexIATA = "#{1}[A-Z]{3}";
    final String ICAO_CODE = "icao_code";
    final String IATA_CODE = "iata_code";

    private FileManager lookupFile;
    private List<Map<String, String>> airportList;

    public AirportConverter() {
        this.lookupFile = new FileManager(AIRPORT_LOOKUP_PATH);
        this.airportList = this.lookupFile.readCSVFile();
    }

    public String getIATAName(String inputCode) {
        String result = "ERROR: Airport IATA code not found";
        inputCode = inputCode.replaceAll("#", "");
        for(Map<String, String> row : this.airportList) {
            if(row == null) continue;
            if(inputCode.equals(row.get(IATA_CODE))) {
                result = row.get(AIRPORT_NAME);
                break;
            }
        }

        return result;
    }

    public String getICAOName(String inputCode) {
        String result = "ERROR: Airport ICAO code not found";
        inputCode = inputCode.replaceAll("#", "");
        for(Map<String, String> row : this.airportList) {
            if(row == null) continue;
            if(inputCode.equals(row.get(ICAO_CODE))) {
                result = row.get(AIRPORT_NAME);
                break;
            }
        }

        return result;
    }

    public String getCodeType(String inputCode) {
        String result = "ERROR: Code type not found";

        if(inputCode.matches(this.regexICAO)) {
            result = this.ICAO_CODE;
        } else if(inputCode.matches(this.regexIATA)) {
            result = this.IATA_CODE;
        }

        return result;
    }
}