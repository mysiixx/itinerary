import java.util.ArrayList;
import java.util.List;

import converters.AirportConverter;
import converters.DateTimeConverter;
import io.FileManager;


public class Prettifier {
    public static void main(String[] args) {
        String helpArg = "-h";
        String usage = "Itinerary usage:\r\n" +
                        "$ java Prettifier.java <input.txt> <output.txt> <airport-lookup.csv>";

        // Check if -h argument is provided
        if(args.length > 0
        && args[0].matches(helpArg)) {
            System.out.println(usage);
            return;
        }
        
        // Check if all 3 arguments are provided
        if(args.length != 3) {
            System.out.println(usage);
            return;
        }
        
        String inputPath = args[0];
        String outputPath = args[1];
        String lookupPath = args[2];

        // Check if input exists
        FileManager inputFile = new FileManager(inputPath);
        if(!inputFile.fileExists()) {
            System.out.println("Input not found");
            return;
        }
        
        // Check if airport lookup exists
        FileManager airportLookup = new FileManager(lookupPath);
        if(!airportLookup.fileExists()) {
            System.out.println("Airport lookup not found");
            return;
        }
        
        FileManager outputFile = new FileManager(outputPath);
        
        // Check if airport lookup is malformed
        AirportConverter airportConverter = new AirportConverter(airportLookup);
        if(airportConverter.isMalformedContent()) {
            System.out.println("Airport lookup malformed");
            return;
        }
        
        DateTimeConverter dateTimeConverter = new DateTimeConverter();
        List<String> inpList = inputFile.readFile();
        List<String> outList = new ArrayList<>();


        boolean lastWasEmpty = false;
        for(String line : inpList) {
            // Replaces backslash sequences
            line = line.replace("\\v", "\n")
                .replace("\\f", "\n")
                .replace("\\r", "\n")
                .replace("\\n", "\n")
                .trim();

            // Keeps track of empty lines and only adds one if there is multiple
            if(line.isEmpty()) {
                if(lastWasEmpty) continue;

                lastWasEmpty = true;
                outList.add("");
                continue;
            }
            lastWasEmpty = false;

            if(dateTimeConverter.isDate(line)) {
                String result = dateTimeConverter.convertDate(line);
                outList.add(result);
            } else if(dateTimeConverter.is12HourTime(line)) {
                String result = dateTimeConverter.convert12HourTime(line);
                outList.add(result);
            } else if(dateTimeConverter.is24HourTime(line)) {
                String result = dateTimeConverter.convert24HourTime(line);
                outList.add(result);
            } else if(airportConverter.hasAirportCode(line)) {
                outList.add(airportConverter.changeFlightText(line));
            } else {
                outList.add(line);
            }
        }

        // Output printing
        System.out.println("|====================|");
        System.out.println("|:.__***OUTPUT***__.:|");
        System.out.println("|====================|");
        for(String line : outList) {
            System.out.println("-* " + line);
        }

        // Writes output to user-specified file
        outputFile.writeFile(outList);
        }
    }