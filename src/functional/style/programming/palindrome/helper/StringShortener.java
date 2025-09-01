package functional.style.programming.palindrome.helper;

public class StringShortener {
    public static String shorten(String input, int maxLength) {
        if (input.length() <= maxLength) {
            return input;
        }
        return input.substring(0, maxLength) + "...";
    }
}
