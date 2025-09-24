package converters;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateTimeConverter {
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
    private final Pattern pattern = Pattern.compile("\\(([^)]+)\\)");
    private final String DATE_REGEX = "D\\(([^)]+)\\)";
    private List<String> dates;
    private List<String> results;

    public DateTimeConverter(List<String> dates) {
        this.results = new ArrayList<>();
        this.dates = dates;
    }

    public List<String> convertDate() {
        String output = "";

        for(String line : dates) {
            Matcher matcher = pattern.matcher(line);

            if(matcher.find()) {
                String match = matcher.group(1);
                OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
                String formatted = this.dateFormatter.format(offsetDateTime);

                output = line.replaceAll(DATE_REGEX, formatted).trim();
            }
        }

        System.out.println(output);
            
        return this.results;
    }

        /*
        private boolean isDate() {

        }

        private boolean is12HourTime() {

        }

        private boolean is24HourTime() {
            
        }
        */
}
