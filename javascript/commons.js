import {PALINDROMO_ANCORAPIU_GROSSO} from "./palindromo-grosso.js";

const testValues = ["", "A", "Anna", "Seba", "Galetta cane", "I topi non avevano nipoti", PALINDROMO_ANCORAPIU_GROSSO]
const BOLD = "\x1b[1m"
const BLUE = "\x1b[34m"
const GREEN = "\x1b[32m"
const RED = "\x1b[31m"
const BRIGHT_YELLOW = "\x1b[93m"
const RESET = "\x1b[0m"

const MAX_DISPLAY_LENGTH = 50
const PAD = "="
const PADDING_LENGTH = 100

export function preProcessInput(inputText) {
    return inputText.replace(/\s+/g, "").toLowerCase()
}

export function testPalindromeFunction(isPalindromeFn, implementation) {
    printPaddedText(" " + isPalindromeFn.name + " " + implementation + " ")
    testValues.forEach(value => {
        let result;
        let color;

        try {
            result = isPalindromeFn(value);
            color = result === true ? GREEN : RED
        } catch (err) {
            if (err instanceof RangeError && err.message.includes("call stack")) {
                result = "Stack Overflow Exception";
                color = BRIGHT_YELLOW
            } else {
                throw err
            }
        }

        console.log(`${BLUE}${shorten(value, MAX_DISPLAY_LENGTH)}${RESET} => palindrome check: ${BOLD}${color}${result}${RESET}`);
    })
}

export function printPaddedText(text = "") {
    const leftPad = Math.floor((PADDING_LENGTH - text.length) / 2);
    const rightPad = PADDING_LENGTH - text.length - leftPad;
    console.log(PAD.repeat(leftPad) + text + PAD.repeat(rightPad));
}

function shorten(input, maxLength) {
    if (input.length <= maxLength) {
        return input;
    }
    return input.substring(0, maxLength) + "...";
}