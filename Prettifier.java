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

        String inputPath = args[0];
        String outputPath = args[1];
        String lookupPath = args[2];

        // Check if -h argument is provided
        if(args.length > 0
            && args[0].matches(helpArg)) {
            System.out.println(usage);
            return;
        }

        // Check if all 3 arguments are provided
        if(args.length != 3) {
            System.out.println(usage);
        }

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

        // TODO: Fix time converting, works by itself but not in this loop
        for(String line : inpList) {
            if(dateTimeConverter.isDate(line)) {
                String result = dateTimeConverter.convertDate(line);
                outList.add(result);
            } else if(dateTimeConverter.is12HourTime(line)) {
                String result = dateTimeConverter.convert12HourTime(line);
                outList.add(result);
            } else if(dateTimeConverter.is24HourTime(line)) {
                String result = dateTimeConverter.convert24HourTime(line);
                outList.add(result);
            } else {
                outList.add(airportConverter.changeFlightText(line));
            }
        }

        System.out.println("OUTPUT:");
        for(String line : outList) {
            System.out.println("* " + line);
        }

        outputFile.writeFile(outList);
        }
    }