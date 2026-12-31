package utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PathFormatters {

    public final static String LAB_INPUT_PATH_FORMAT = "src/inputs/lab/input%d.txt";
    public final static String EX_INPUT_PATH_FORMAT = "src/inputs/exercise/%s";

//    TODO: Research Generics upper and lower bound?
//    TODO: format file extension and input file to output file name

    public static String generateOutputPathAsString(Class<? extends Object> clazz) {
        String output = "src/outputs/%s/%s%s";
        String className = clazz.getSimpleName();

        String regex = "^(?<type>Lab|Ex)(?<seq>\\d{2})(?<name>([A-Z][a-z]+)+)$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(className);
        matcher.find();

        String type = switch (matcher.group("type")) {
            case "Lab" -> "lab";
            case "Ex" -> "exercise";
            default -> null;
        };

        String seq = matcher.group("seq");
        String parsedName = parseName(matcher.group("name"));

        return output.formatted(type, seq, parsedName);
    }

    public static String generateOutputPathAsString(Class<? extends Object> clazz, int postfix) {
        return "%s-%d".formatted(generateOutputPathAsString(clazz), postfix);
    }

    private static String parseName(String problemName) {
        StringBuilder sb = new StringBuilder();

        for (char c : problemName.toCharArray()) {
            if (Character.isUpperCase(c)) sb.append("-").append(Character.toLowerCase(c));
            else sb.append(c);
        }

        return sb.toString();
    }
}