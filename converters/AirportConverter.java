package converters;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.FileManager;

public class AirportConverter {
    private final String REGEX_CODE = "\\*?#{1,2}[A-Z]{3,4}";
    private final String ISO_COUNTRY = "iso_country";
    private final String AIRPORT_NAME = "name";
    private final String MUNICIPALITY = "municipality";
    private final String COORDINATES = "coordinates";
    private final String REGEX_ICAO = "\\*?#{2}[A-Z]{4}";
    private final String REGEX_IATA = "\\*?#[A-Z]{3}";
    private final Pattern PATTERN_CODE;
    
    private List<Map<String, String>> airportList;

    final String ICAO_CODE = "icao_code";
    final String IATA_CODE = "iata_code";
    

    public AirportConverter(FileManager airportLookup) {
        this.PATTERN_CODE = Pattern.compile(this.REGEX_CODE);
        this.airportList = airportLookup.readCSVFile();
    }

    public String getIATAName(String inputCode, boolean isCityCode) {
        String result = "ERROR: Airport name not found for IATA code: [" + inputCode + "]";
        if(inputCode.contains("#")) inputCode = inputCode.replaceAll("#", "");
        if(isCityCode) inputCode = inputCode.replace("*", "");

        for(Map<String, String> row : this.airportList) {
            if(row == null) continue;
            if(inputCode.equals(row.get(IATA_CODE))) {
                result = isCityCode ? row.get(MUNICIPALITY) : row.get(AIRPORT_NAME);
            }
        }

        return result;
    }

    public String getICAOName(String inputCode, boolean isCityCode) {
        String result = "ERROR: Airport name not found for ICAO code: [" + inputCode + "]";
        if(inputCode.contains("#")) inputCode = inputCode.replaceAll("#", "");
        if(isCityCode) inputCode = inputCode.replace("*", "");

        for(Map<String, String> row : this.airportList) {
            if(row == null) continue;
            if(inputCode.equals(row.get(ICAO_CODE))) {
                result = isCityCode ? row.get(MUNICIPALITY) : row.get(AIRPORT_NAME);
            }
        }

        return result;
    }

    public String getCodeType(String inputCode) {
        String result = "ERROR: Code type not found for: [" + inputCode + "]";

        if(inputCode.matches(this.REGEX_ICAO)) {
            result = this.ICAO_CODE;
        } else if(inputCode.matches(this.REGEX_IATA)) {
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
            if(isEmpty(map.get(this.ICAO_CODE))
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

    public String changeFlightText(String input) {
        List<String> airportNames = new ArrayList<>();
        List<String> airportCodes = new ArrayList<>();
        String result = "";
        
        // Finds airport codes from a String and adds them to a List
        airportCodes.addAll(extractAirportCode(input));
            
            // Converts all airport codes to airport names
            // Keeps code if name is not found
            for(String code : airportCodes) {
                String codeType = getCodeType(code);
                
                String name = "";
                boolean isCityCode = isCityCode(code);
                if(codeType.equals(this.ICAO_CODE)) {
                    name = getICAOName(code, isCityCode);
                } else if(codeType.equals(this.IATA_CODE)) {
                    name = getIATAName(code, isCityCode);
                } else {
                    airportNames.add(code);
                    name = "ERROR: Code not found from lookup: [" + code + "]";
                }
                
                if(!name.contains("ERROR")) {
                    airportNames.add(name);
                }
                // Prints out error messages if there are any
                if(codeType.contains("ERROR")) {
                    System.out.println(codeType);
                }
                if(name.contains("ERROR")) {
                    System.out.println(name);
                    airportNames.add(code);
                }
            }
            result = replaceCodesWithNames(airportNames, input);


        return result;
    }

    public boolean hasAirportCode(String input) {
        Matcher matcher = this.PATTERN_CODE.matcher(input);
        return matcher.find();
    }

    private boolean isCityCode(String inputCode) {
        return inputCode.charAt(0) == '*';
    }

    private List<String> extractAirportCode(String input) {
        List<String> extractedCodes = new ArrayList<>();
        Matcher matcher = this.PATTERN_CODE.matcher(input);

        while(matcher.find()) {
            extractedCodes.add(matcher.group().trim());
        }

        return extractedCodes;
    }

    private String replaceCodesWithNames(List<String> airportNames, String line) {
        Matcher matcher = this.PATTERN_CODE.matcher(line);

        while(matcher.find()) {
            String code = matcher.group().trim();
            line = line.replace(code, airportNames.get(0));
            airportNames.remove(0);
        }

        return line;
    }

    private boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }
}