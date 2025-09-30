package converters;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateTimeConverter {
    private final DateTimeFormatter FORMATTER_DATE = DateTimeFormatter.ofPattern("dd MMM yyyy");
    private final DateTimeFormatter FORMATTER_T12 = DateTimeFormatter.ofPattern("hh:mma (xxx)");
    private final DateTimeFormatter FORMATTER_T24 = DateTimeFormatter.ofPattern("HH:mm (xxx)");
    private final String REGEX_DATE = "D\\((\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(Z|[+-]\\d{2}:\\d{2}))\\)";
    private final String REGEX_T12 = "T12\\((\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(Z|[+-]\\d{2}:\\d{2}))\\)";
    private final String REGEX_T24 = "T24\\((\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(Z|[+-]\\d{2}:\\d{2}))\\)";
    private final Pattern PATTERN_DATE;
    private final Pattern PATTERN_T12;
    private final Pattern PATTERN_T24;

    public DateTimeConverter() {
        this.PATTERN_DATE = Pattern.compile(this.REGEX_DATE);
        this.PATTERN_T12 = Pattern.compile(this.REGEX_T12);
        this.PATTERN_T24 = Pattern.compile(this.REGEX_T24);
    }

    public String convertDate(String input) {
        String output = "";
        Matcher matcher = this.PATTERN_DATE.matcher(input);

        if(matcher.find()) {
            String match = matcher.group(1);
            OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
            String formatted = this.FORMATTER_DATE.format(offsetDateTime);

            output = input.replaceAll(REGEX_DATE, formatted).trim();
            return output;
        }

        return input;
    }

    public String convert12HourTime(String input) {
        Pattern time12Pattern = Pattern.compile(this.REGEX_T12);
        Matcher time12Matcher = time12Pattern.matcher(input);
        String output = "";

        if(time12Matcher.find()) {
            String match = time12Matcher.group(1);
            OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
            String formatted = this.FORMATTER_T12.format(offsetDateTime);

            output = input.replaceAll(this.REGEX_T12, formatted);
            return output;
        }

        return input;
    }

    public String convert24HourTime(String input) {
        Pattern time24Pattern = Pattern.compile(this.REGEX_T24);
        Matcher time24Matcher = time24Pattern.matcher(input);
        String output = "";

        if(time24Matcher.find()) {
            String match = time24Matcher.group(1);
            OffsetDateTime offsetDateTime = OffsetDateTime.parse(match);
            String formatted = this.FORMATTER_T24.format(offsetDateTime);

            output = input.replaceAll(this.REGEX_T24, formatted);
            return output;
        }

        return input;
    }

        public boolean isDate(String input) {
            Matcher matcher = this.PATTERN_DATE.matcher(input);
            return matcher.find();
        }

        public boolean is12HourTime(String input) {
            Matcher matcher = this.PATTERN_T12.matcher(input);
            return matcher.find();
        }

        public boolean is24HourTime(String input) {
            Matcher matcher = this.PATTERN_T24.matcher(input);
            return matcher.find();
        }
}
