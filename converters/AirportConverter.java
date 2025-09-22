package converters;

import java.util.List;
import java.util.Map;

import io.FileManager;

public class AirportConverter {
    private final String ISO_COUNTRY = "iso_country";
    private final String AIRPORT_NAME = "name";
    private final String MUNICIPALITY = "municipality";
    private final String COORDINATES = "coordinates";
    private final String regexICAO = "#{2}[A-Z]{4}";
    private final String regexIATA = "#{1}[A-Z]{3}";
    final String ICAO_CODE = "icao_code";
    final String IATA_CODE = "iata_code";

    private List<Map<String, String>> airportList;

    public AirportConverter(FileManager airportLookup) {
        this.airportList = airportLookup.readCSVFile();
    }

    public String getIATAName(String inputCode) {
        String result = "ERROR: Airport IATA code not found";
        if(inputCode.contains("#")) inputCode = inputCode.replaceAll("#", "");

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
        if(inputCode.contains("#")) inputCode = inputCode.replaceAll("#", "");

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

    public boolean isMalformedContent() {
        for(Map<String, String> map : this.airportList) {
            // Check if keys exist
            if(!map.containsKey(this.ICAO_CODE)
                || !map.containsKey(this.ISO_COUNTRY)
                || !map.containsKey(this.IATA_CODE)
                || !map.containsKey(this.AIRPORT_NAME)
                || !map.containsKey(this.MUNICIPALITY)
                || !map.containsKey(this.COORDINATES)) {
                return true;
            }
            // Check if values exist
            if (isEmpty(map.get(this.ICAO_CODE))
                || isEmpty(map.get(this.ISO_COUNTRY))
                || isEmpty(map.get(this.IATA_CODE))
                || isEmpty(map.get(this.AIRPORT_NAME))
                || isEmpty(map.get(this.MUNICIPALITY))
                || isEmpty(map.get(this.COORDINATES))) {
                return true;
            }
        }

        return false;
    }

    private boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }
}