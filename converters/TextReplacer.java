package converters;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.FileManager;

public class TextReplacer {
    private final String CODE_REGEX = "#{1,2}[A-Z]{3,4}";
    private final Pattern CODE_PATTERN = Pattern.compile(this.CODE_REGEX);

    private FileManager outputFile;
    private AirportConverter airportConverter;
    private List<String> fileContents;
    private List<String> airportNames;
    private List<String> airportCodes;

    public TextReplacer(FileManager inputFile, FileManager outputFile, AirportConverter airportConverter) {
        this.airportConverter = airportConverter;
        this.fileContents = inputFile.readFile();
        this.outputFile = outputFile;
        this.airportCodes = new ArrayList<>();
        this.airportNames = new ArrayList<>();
    }

    // TODO: Fix output for multiple lines of input
    public List<String> changeFlightText() {
        List<String> results = new ArrayList<>();

        // Finds airport codes from a String and adds them to a List
        for(String line : this.fileContents) {
            this.airportCodes.addAll(extractAirportCode(line));
            
            // Converts all airport codes to airport names
            for(String code : this.airportCodes) {
                String codeType = this.airportConverter.getCodeType(code);
                if(codeType.equals(this.airportConverter.ICAO_CODE)) {
                    this.airportNames.add(this.airportConverter.getICAOName(code));
                } else if(codeType.equals(this.airportConverter.IATA_CODE)) {
                    this.airportNames.add(this.airportConverter.getIATAName(code));
                }
            }

            if(isValidContent(this.airportNames, this.airportCodes.size())) {
                results.add(replaceCodesWithNames(line));
            } else {
                results.add(line);
            }
        }

        this.outputFile.writeFile(results);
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

    // Checks if content is valid
    private boolean isValidContent(List<String> content, int amountOfCodes) {
        if(content.size() < amountOfCodes) return false;

        for(String line : content) {
            if(line.toLowerCase().contains("error")) {
                System.out.println(line);
                return false;
            }
        }

        return true;
    }
}