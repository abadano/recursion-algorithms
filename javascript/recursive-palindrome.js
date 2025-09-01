import {preProcessInput, testPalindromeFunction} from "./commons.js"

function isPalindrome(text) {
    text = preProcessInput(text)
    return isPalindromeInternal(text)
}

function isPalindromeInternal(text) {
    if (text.length <= 1) {
        return true;
    }

    return text[0] === text[text.length - 1] &&
        isPalindromeInternal(text.substring(1, text.length - 1));
}

export function testRecursivePalindrome() {
    testPalindromeFunction(isPalindrome, "Recursive")
}