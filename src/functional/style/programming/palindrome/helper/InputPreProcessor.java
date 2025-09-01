package functional.style.programming.palindrome.helper;

public class InputPreProcessor {
    public static String process(String input) {
        return input.replaceAll("\\s+", "").toLowerCase();
    }
}
