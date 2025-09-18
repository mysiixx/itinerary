package converters;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.FileManager;

public class TextReplacer {
    private final String INPUT_PATH = "./input.txt";
    private final String ERROR_NO_TEXT = "ERROR: No text found";
    private final String CODE_REGEX = "#{1,2}[A-Z]{3,4}";
    private final Pattern CODE_PATTERN = Pattern.compile(this.CODE_REGEX);

    private FileManager fileManager;
    private AirportConverter airportConverter;
    private List<String> fileContents;

    public TextReplacer(AirportConverter airportConverter) {
        this.fileManager = new FileManager(INPUT_PATH);
        this.airportConverter = airportConverter;
        this.fileContents = fileManager.readFile();
    }

    // TODO: Fix output for multiple lines of input
    public List<String> changeFlightText() {
        List<String> airportCodes = new ArrayList<>();
        List<String> airportNames = new ArrayList<>();
        List<String> results = new ArrayList<>();

        // Finds airport codes from a String and adds them to a List
        for(String line : fileContents) {
            airportCodes.addAll(extractAirportCode(line));
            
            // Converts all airport codes to airport names
            for(String code : airportCodes) {
                String codeType = this.airportConverter.getCodeType(code);
                if(codeType.equals(this.airportConverter.ICAO_CODE)) {
                    airportNames.add(this.airportConverter.getICAOName(code));
                } else if(codeType.equals(this.airportConverter.IATA_CODE)) {
                    airportNames.add(this.airportConverter.getIATAName(code));
                }
            }

            // TODO: Separate error messages
            if(isValidContent(airportNames)) {
                results.add(replaceCodesWithNames(line, airportNames));
            }
        }
        
        if(results.size() == 0) results.add(ERROR_NO_TEXT);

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

    private String replaceCodesWithNames(String line, List<String> airportNames) {
        Matcher matcher = this.CODE_PATTERN.matcher(line);

        while(matcher.find()) {
            String code = matcher.group().trim();
            line = line.replace(code, airportNames.get(0));
            airportNames.remove(0);
        }

        return line;
    }

    // Checks if content has errors
    private boolean isValidContent(List<String> content) {
        for(String line : content) {
            if(line.toLowerCase().contains("error")) return false;
        }

        return true;
    }
}