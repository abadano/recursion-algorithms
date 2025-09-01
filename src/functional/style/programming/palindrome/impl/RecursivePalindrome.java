package functional.style.programming.palindrome.impl;

import functional.style.programming.palindrome.Palindrome;

import static functional.style.programming.palindrome.helper.InputPreProcessor.process;

public class RecursivePalindrome implements Palindrome {

    @Override
    public boolean isPalindrome(String text) {
        return isPalindromeInternal(process(text));
    }

    private boolean isPalindromeInternal(String text) {
        if (text.length() <= 1) {
            return true;
        }

        return (text.charAt(0) == text.charAt(text.length() - 1)) &&
                isPalindromeInternal(text.substring(1, text.length() - 1));
    }
}
