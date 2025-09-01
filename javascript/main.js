import {testProceduralPalindrome} from "./procedural-palindrome.js";
import {testRecursivePalindrome} from "./recursive-palindrome.js";
import {testTailRecursivePalindrome} from "./recursive-tail-palindrome.js";
import {testTrampolineTestPalindrome} from "./trampoline-palindrome.js";
import {printPaddedText} from "./commons.js";

const testSuite = [testProceduralPalindrome,
    testRecursivePalindrome,
    testTailRecursivePalindrome,
    testTrampolineTestPalindrome
]

testSuite.forEach(fn => fn())
printPaddedText()