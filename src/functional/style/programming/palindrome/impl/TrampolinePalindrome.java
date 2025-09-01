package functional.style.programming.palindrome.impl;

import functional.style.programming.palindrome.Palindrome;
import functional.style.programming.tailcall.TailCall;

import static functional.style.programming.palindrome.helper.InputPreProcessor.process;

public class TrampolinePalindrome implements Palindrome {

    @Override
    public boolean isPalindrome(String text) {
        text = process(text);
        return isPalindrome(text, 0, text.length() - 1).process();
    }

    private static TailCall<Boolean> isPalindrome(String text, int left, int right) {
        if (left >= right) {
            return TailCall.done(Boolean.TRUE);
        }

        if (text.charAt(left) != text.charAt(right)) {
            return TailCall.done(Boolean.FALSE);
        }

        return () -> isPalindrome(text, left + 1, right - 1);
    }
}
