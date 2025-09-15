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
    }
}