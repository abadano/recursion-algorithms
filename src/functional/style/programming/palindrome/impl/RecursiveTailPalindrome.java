package functional.style.programming.palindrome.impl;

import functional.style.programming.palindrome.Palindrome;

import static functional.style.programming.palindrome.helper.InputPreProcessor.process;

public class RecursiveTailPalindrome implements Palindrome {

    private static RecursiveTailPalindrome instance;

    @Override
    public boolean isPalindrome(String text) {
        text = process(text);
        return isPalindrome(text, 0, text.length() - 1);
    }

    private boolean isPalindrome(String text, int left, int right) {
        if (left >= right) {
            return true;
        }

        if (text.charAt(left) != text.charAt(right)) {
            return false;
        }

        return isPalindrome(text, left + 1, right - 1);
    }
}
