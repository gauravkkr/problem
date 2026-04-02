import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

Class Loganalyzer{

    private static final String LOG_PATTERN = "^\\[(.*?)\\] (INFO|WARN|ERROR) - (.*)$";

    public static void main(String[] args) {
        String logFile = "app.log";
        Map<String, Integer> levelCounts = new HashMap<>();
        Map<String, Integer> errorMessages = new HashMap<>();

        Pattern pattern = Pattern.compile(LOG_PATTERN);

        try (Stream<String> lines = Files.lines(Paths.get(logFile))) {
            lines.forEach(line -> {
                Matcher matcher = pattern.matcher(line);
                if (matcher.matches()) {
                    String level = matcher.group(2);
                    String message = matcher.group(3);
                    levelCounts.put(level, levelCounts.getOrDefault(level, 0) + 1);
                    
                    if ("ERROR".equals(level)) {
                        errorMessages.put(message, errorMessages.getOrDefault(message, 0) + 1);
                    }
                }
            });

            System.out.println("Log Statistics:");
            levelCounts.forEach((level, count) -> System.out.println(level + ": " + count));
            
            System.out.println("\nTop Errors:");
            errorMessages.forEach((msg, count) -> System.out.println(count + " times: " + msg));

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}



