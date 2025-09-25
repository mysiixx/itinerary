package converters;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateTimeConverter {
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
    private final DateTimeFormatter time12Formatter = DateTimeFormatter.ofPattern("hh:mma (xxx)");
    private final String DATE_REGEX = "D\\(([^)]+)\\)";
    private final String TIME12H_REGEX = "T12\\(([^)]+)\\)";
    private final String TIME24H_REGEX = "T24\\(([^)]+)\\)";
    private final String GENERAL_FORMAT_REGEX = "\\(([^)]+)\\)";
    private final Pattern generalPattern = Pattern.compile(this.GENERAL_FORMAT_REGEX);

    public DateTimeConverter() {}

    public String convertDate(String input) {
        String output = "";
        Pattern datePattern = Pattern.compile(this.GENERAL_FORMAT_REGEX);
        Matcher matcher = datePattern.matcher(input);

        if(matcher.find()) {
            String match = matcher.group(1);
            OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
            String formatted = this.dateFormatter.format(offsetDateTime);

            output = input.replaceAll(DATE_REGEX, formatted).trim();
            return output;
        }

        return input;
    }

    public String convert12HourTime(String input) {
        Pattern time12Pattern = Pattern.compile(this.TIME12H_REGEX);
        Matcher time12Matcher = time12Pattern.matcher(input);
        String output = "";

        if(time12Matcher.find()) {
            String match = time12Matcher.group(1);
            OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
            String formatted = this.time12Formatter.format(offsetDateTime);

            output = input.replaceAll(this.TIME12H_REGEX, formatted);
            return output;
        }

        return input;
    }

    public String convert24HourTime(String input) {
        Pattern time24Pattern = Pattern.compile(this.TIME24H_REGEX);
        Matcher time24Matcher = time24Pattern.matcher(input);
        String output = "";

        if(time24Matcher.find()) {
            String match = time24Matcher.group(1);
            OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
            String formatted = this.time12Formatter.format(offsetDateTime);

            output = input.replaceAll(this.TIME24H_REGEX, formatted);
            return output;
        }

        return input;
    }

        public boolean isDate(String input) {
            Matcher matcher = this.generalPattern.matcher(input);
            return matcher.find();
        }

        public boolean is12HourTime(String input) {
            Matcher matcher = this.generalPattern.matcher(input);
            return matcher.find();
        }

        public boolean is24HourTime(String input) {
            Matcher matcher = this.generalPattern.matcher(input);
            return matcher.find();
        }
}
