import {preProcessInput, testPalindromeFunction} from "./commons.js"

function trampoline(fn) {
    let result = fn;
    while (typeof result === "function") {
        result = result();
    }
    return result;
}

function isPalindrome(text) {
    text = preProcessInput(text)
    return trampoline(() => isPalindromeInternal(text, 0, text.length - 1));
}

function isPalindromeInternal(text, left, right) {
    if (left >= right) {
        return true;
    }

    if (text[left] !== text[right]) {
        return false;
    }

    return () => isPalindromeInternal(text, left + 1, right - 1);
}

export function testTrampolineTestPalindrome() {
    testPalindromeFunction(isPalindrome, "Trampoline")
}