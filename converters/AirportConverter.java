package converters;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.FileManager;

public class AirportConverter {
    private final String CODE_REGEX = "#{1,2}[A-Z]{3,4}";
    private final Pattern CODE_PATTERN = Pattern.compile(this.CODE_REGEX);
    private final String ISO_COUNTRY = "iso_country";
    private final String AIRPORT_NAME = "name";
    private final String MUNICIPALITY = "municipality";
    private final String COORDINATES = "coordinates";
    private final String regexICAO = "#{2}[A-Z]{4}";
    private final String regexIATA = "#{1}[A-Z]{3}";
    
    private List<Map<String, String>> airportList;
    private List<String> fileContents;
    private List<String> airportNames;
    private List<String> airportCodes;

    final String ICAO_CODE = "icao_code";
    final String IATA_CODE = "iata_code";
    

    public AirportConverter(FileManager airportLookup, FileManager inputFile, FileManager outputFile) {
        this.fileContents = inputFile.readFile();
        this.airportCodes = new ArrayList<>();
        this.airportNames = new ArrayList<>();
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

    // TODO: Fix output for multiple lines of input
    public List<String> changeFlightText() {
        List<String> results = new ArrayList<>();

        // Finds airport codes from a String and adds them to a List
        for(String line : this.fileContents) {
            this.airportCodes.addAll(extractAirportCode(line));
            
            // Converts all airport codes to airport names
            for(String code : this.airportCodes) {
                String codeType = getCodeType(code);
                if(codeType.equals(this.ICAO_CODE)) {
                    this.airportNames.add(getICAOName(code));
                } else if(codeType.equals(this.IATA_CODE)) {
                    this.airportNames.add(getIATAName(code));
                }
            }

            if(isValidContent(this.airportNames, this.airportCodes.size())) {
                results.add(replaceCodesWithNames(line));
            } else {
                results.add(line);
            }
        }

        return results;
    }

    private List<String> extractAirportCode(String input) {
        List<String> extractedCodes = new ArrayList<>();
        Matcher matcher = this.CODE_PATTERN.matcher(input);

        while(matcher.find()) {
            extractedCodes.add(matcher.group().trim());
        }

        return extractedCodes;
    }

    private String replaceCodesWithNames(String line) {
        Matcher matcher = this.CODE_PATTERN.matcher(line);

        while(matcher.find()) {
            String code = matcher.group().trim();
            line = line.replace(code, this.airportNames.get(0));
            this.airportNames.remove(0);
        }

        return line;
    }

    // Checks if airport name content is valid
    private boolean isValidContent(List<String> names, int amountOfCodes) {
        if(names.size() < amountOfCodes) return false;

        for(String line : names) {
            if(line.toLowerCase().contains("error")) {
                System.out.println(line);
                return false;
            }
        }

        return true;
    }

    private boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }
}