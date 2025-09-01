package functional.style.programming.palindrome.test;

import static functional.style.programming.palindrome.Constants.Styles.PAD;
import static functional.style.programming.palindrome.Constants.Styles.PADDING_LENGTH;

import functional.style.programming.palindrome.*;
import functional.style.programming.palindrome.impl.ProceduralPalindrome;
import functional.style.programming.palindrome.impl.RecursivePalindrome;
import functional.style.programming.palindrome.impl.RecursiveTailPalindrome;
import functional.style.programming.palindrome.impl.TrampolinePalindrome;

import java.util.List;

public class PalindromeTest {

    private static final List<Palindrome> palindromes = List.of(new ProceduralPalindrome(), new RecursivePalindrome(),
            new RecursiveTailPalindrome(), new TrampolinePalindrome());

    private static final List<String> testValues = List.of("", "A", "Anna", "Seba", "Galetta cane",
            "I topi non avevano nipoti", Constants.PALINDROMO_GROSSO);

    public static void printResultsForAllImplementations() {
        for (Palindrome palindrome : palindromes) {
            testPalindrome(palindrome);
        }
        printPaddedText("");
    }

    public static void testPalindrome(Palindrome palindrome) {
        printPaddedText(String.format(" %s ", palindrome.getClass().getSimpleName()));
        for (String testValue : testValues) {
            palindrome.printResult(testValue);
        }
    }

    private static void printPaddedText(String text) {
        int leftPad = (PADDING_LENGTH - text.length()) / 2;
        int rightPad = PADDING_LENGTH - text.length() - leftPad;
        System.out.println(PAD.repeat(leftPad) + text + PAD.repeat(rightPad));
    }
}
