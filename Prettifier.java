import java.util.List;

import converters.AirportConverter;
import converters.TextReplacer;
import io.FileManager;


public class Prettifier {
    public static void main(String[] args) {
        String helpArg = "-h";
        String usage = "Itinerary usage:\r\n" +
                        "$ java Prettifier.java ./input.txt ./output.txt ./airport-lookup.csv";
        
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
        FileManager inputFile = new FileManager(args[0]);
        if(!inputFile.fileExists()) {
            System.out.println("Input not found");
            return;
        }

        // Check if airport lookup exists
        FileManager airportLookup = new FileManager(args[2]);
        if(!airportLookup.fileExists()) {
            System.out.println("Airport lookup not found");
            return;
        }
        
        // Check if airport lookup is malformed
        AirportConverter ac = new AirportConverter(airportLookup);
        if(ac.isMalformedContent()) {
            System.out.println("Airport lookup malformed");
            return;
        }

        FileManager outputFile = new FileManager(args[1]);

        TextReplacer textReplacer = new TextReplacer(inputFile, outputFile, ac);
        List<String> text = textReplacer.changeFlightText();
        System.out.println("OUTPUT:");
        for(String line : text) {
            System.out.println("* " + line);
        }

        ac.isMalformedContent();
        //System.out.println(ac.getIATAName("HAJ"));
    }
}