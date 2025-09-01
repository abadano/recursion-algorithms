package functional.style.programming.palindrome;

import static functional.style.programming.palindrome.helper.StringShortener.shorten;
import static functional.style.programming.palindrome.Constants.Colors.*;
import static functional.style.programming.palindrome.Constants.Styles.MAX_DISPLAY_LENGTH;

public interface Palindrome {

    boolean isPalindrome(String text);

    default void printResult(String text) {
        String result;
        String color;

        try {
            boolean isPal = isPalindrome(text);
            result = String.valueOf(isPal);
            color = isPal ? GREEN : RED;
        } catch (StackOverflowError e) {
            result = "Stack Overflow Exception";
            color = BRIGHT_YELLOW;
        }

        String displayText = shorten(text, MAX_DISPLAY_LENGTH);
        System.out.printf("%s%s%s => palindrome check: %s%s%s%s%n",
                BLUE, displayText, RESET, BOLD, color, result, RESET);
    }
}
