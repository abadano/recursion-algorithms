import {preProcessInput, testPalindromeFunction} from "./commons.js"

function isPalindrome(text) {
    text = preProcessInput(text);
    let start = 0
    let end = text.length - 1

    while (start < end) {
        if (text[start] !== text[end]) {
            return false;
        }
        start++;
        end--;
    }
    return true;
}

export function testProceduralPalindrome() {
    testPalindromeFunction(isPalindrome, "Procedural")
}