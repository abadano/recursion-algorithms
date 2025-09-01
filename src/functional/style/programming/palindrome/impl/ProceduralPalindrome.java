package functional.style.programming.palindrome.impl;

import functional.style.programming.palindrome.Palindrome;
import functional.style.programming.palindrome.helper.InputPreProcessor;

public class ProceduralPalindrome implements Palindrome {

    @Override
    public boolean isPalindrome(String text) {
        text = InputPreProcessor.process(text);
        int start = 0; int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }
}
