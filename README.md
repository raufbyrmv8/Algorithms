# Algorithms

> AZ: Bu repo **Arrays, Loops, Matrices, Strings və C-strings** üzrə DSA məşqlərimi saxlayır. Aşağıdakı struktur, adlandırma qaydaları, commit/PR şablonları və çalışdırma təlimatları ilə rahat işləmək üçündür.

**Algorithms & Data Structures practice in Java (and some C++/C-strings).**  
Topics covered: arrays, loops, matrices, Strings, and C-strings. Each solution favors **iterative** approaches and includes notes on **time/space complexity**.

<p align="left">
  <a href="https://opensource.org/licenses/MIT"><img alt="License" src="https://img.shields.io/badge/License-MIT-green.svg"></a>
  <img alt="Java" src="https://img.shields.io/badge/Java-17%2B-orange">
  <img alt="Build" src="https://img.shields.io/badge/build-simple-lightgrey">
</p>

---

## Table of Contents
- [Structure](#structure)
- [How to Run](#how-to-run)
- [Problem Sets](#problem-sets)
    - [Loops](#loops)
    - [Arrays](#arrays)
    - [Strings](#strings)
    - [Matrices](#matrices)
- [Conventions](#conventions)
    - [File & Class Names](#file--class-names)
    - [Branching & Commits](#branching--commits)
    - [PR Template](#pr-template)
- [Complexity Notes](#complexity-notes)
- [Roadmap](#roadmap)
- [License](#license)

---

## Structure

```text
Algorithms/
├─ java/
│  ├─ loops/
│  │  ├─ FriendlyNumber.java
│  │  ├─ GreatestCommonDivisor.java
│  │  ├─ LeastCommonMultiple.java
│  │  ├─ LeastCommonMultipleFrom1toN.java
│  │  ├─ MaximumDigitFinder.java
│  │  ├─ MaximumDigitOccurrence.java
│  │  ├─ OddDigitCount.java
│  │  └─ PalindromeNumberCheck.java
│  ├─ arrays/
│  │  ├─ ArithmeticProgressionChecker.java
│  │  ├─ CheckSymmetryOfArrayElements.java
│  │  ├─ ClosestValueToMinMaxAndMean.java
│  │  ├─ CountDistinctElementsInNondecreasingSequence.java
│  │  ├─ CountDistinctElementsInUnorderedSequence.java
│  │  ├─ CountLocalMinimaAndMaxima.java
│  │  ├─ CountOccurrencesOfSubsequence.java
│  │  ├─ CyclicallyShiftArrayElementsToTheRight.java
│  │  ├─ EvenNumbersInEvenPlacesCounter.java
│  │  ├─ FirstAndLastMaximumElementsFinder.java
│  │  ├─ GeometricProgressionChecker.java
│  │  ├─ GroupPositiveAndNegativeElementsInArray.java
│  │  ├─ LastOccurrenceIndexFinder.java
│  │  ├─ LengthOfLargestAscendingPortion.java
│  │  ├─ MaximumLengthOfConsecutiveZeros.java
│  │  ├─ ReplaceArrayElementsWithHalfTheSumOfNeighbors.java
│  │  ├─ ReverseArrayElementsUpToK.java
│  │  ├─ ReverseArrayElementsFromKToN.java
│  │  ├─ ReverseArrayElementsFromKToL.java
│  │  ├─ SequenceMinimumAndMaximumValueFinder.java
│  │  ├─ SequenceOrderChecker.java
│  │  ├─ SortArrayInAscendingOrder.java
│  │  └─ SwapMaximumAndMinimumElements.java
│  ├─ strings/
│  │  ├─ CapitalizeWordsInAString.java
│  │  ├─ CheckPalindrome.java
│  │  ├─ CountVowelsInAString.java
│  │  ├─ InsertDashBetweenOdds.java
│  │  ├─ LargestWordInAString.java
│  │  ├─ LongestCommonSubstring.java
│  │  ├─ RemoveSpecialCharacters.java
│  │  ├─ ReverseAString.java
│  │  ├─ ShiftLettersInAString.java
│  │  ├─ SortCharactersInAString.java
│  │  ├─ StringCompression.java
│  │  └─ VerifyLetterExistence.java
│  └─ matrices/
│     ├─ AverageOfExtremeValues.java
│     ├─ ColumnSumToArray.java
│     ├─ ColumnsWithSymmetricalSequences.java
│     ├─ ColumnValueDifferencesToArray.java
│     ├─ DiagonalSums.java
│     ├─ DiagonalAndAboveZeroing.java
│     ├─ CountUniqueElements.java
│     ├─ CountRowsWithPermutations.java
│     ├─ Fill5x6ArrayInASpecificPattern.java
│     ├─ Fill5x6MatrixInASpecificPattern.java
│     ├─ MaximumModuloElement.java
│     ├─ MinimumColumnValuesToArray.java
│     ├─ MinimumRowValuesToArray.java
│     ├─ MirrorMatrixAlongMainDiagonal.java
│     ├─ MirrorMatrixAlongSecondaryDiagonal.java
│     ├─ MirrorMatrixHorizontally.java
│     ├─ MirrorMatrixVertically.java
│     ├─ MonotonicSequencesInRows.java
│     ├─ RearrangeRowsByFirstColumn.java
│     ├─ ReplaceElementsAboveAndBelowMainDiagonal.java
│     ├─ RotateMatrixInPositiveDirections.java
│     ├─ RowSumToArray.java
│     ├─ RowProductToArray.java
│     ├─ RowsWithAllZeros.java
│     ├─ RowsWithEqualElements.java
│     ├─ SwapColumnsInIntegerMatrix.java
│     ├─ SwapColumnsWithMinimumAndMaximum.java
│     ├─ SwapRowsAndColumns.java
│     └─ SwapRowsWithExtremeValues.java
└─ docs/
   └─ notes.md

> Tip: Keep one **class = one problem**, with a short header comment describing approach & complexity.

---

## How to Run

### Java (simple)
```bash
# compile and run a single file
javac -encoding UTF-8 java/arrays/SequenceOrderChecker.java
java -cp java arrays.SequenceOrderChecker

Java (with Gradle — optional)

./gradlew test         # if JUnit tests are added
./gradlew run          # if an application plugin/main class is configured

C++ / C-strings (optional)

g++ -std=c++17 -O2 cpp/cstrings/palindrome_cstr.cpp -o app && ./app

Problem Sets

Loops

GCD (Euclid), LCM, LCM(1..N), Friendly/Amicable numbers, max digit & frequency,
odd-digit count, numeric palindrome (no strings), perfect numbers,
power-of-two check, prime check/factorization/primes-in-range,
sum-of-squares representation, twin primes.

Arrays

AP/GP check, symmetry, closest to min/max/mean, distinct counts (sorted/unsorted),
local minima & maxima, subsequence occurrences, cyclic shifts, last occurrence index,
longest ascending run, max consecutive zeros, half-sum replacement, segment reversals (prefix/suffix/range),
min/max finder, order checker, sorting baseline, swap min↔max.

Strings

Capitalize words, palindrome (two-pointers; optional ignore non-alnum), vowel count,
insert dashes between odd digits, largest word, longest common substring (DP),
remove special characters, reverse string, Caesar shift, sort characters,
RLE compression, letter existence.

Matrices

Column sums/mins/ranges, average of extremes, symmetric columns, diagonal sums,
zero upper triangle, unique count, permutation rows, fixed 5×6 patterns,
max |element|, row mins, transpose/anti-diagonal mirror,
horizontal/vertical mirror, monotone rows, sort by first column,
replace above/below main diag, rotations 90°/180°/270°, row sums/products,
all-zero rows, all-equal rows, swap rows/cols & swaps by extremes.

Complexity Notes

Favor O(n) single-pass scans; note when O(n log n) (sorting) or O(n·m) (DP LCS).

Use long accumulators for sums/products to avoid overflow.

Prefer O(1) extra space unless clarity requires an auxiliary structure.

Roadmap

 Add JUnit tests per topic (src/test/java/...).

 Benchmark micro-cases (JMH) for selected algorithms.

 Add C++ mirrors for key problems (including C-strings safety).

 CI: GitHub Actions for compile + tests.

 Docs: brief explanations and pitfalls in docs/notes.md.

License

This project is licensed under the MIT License.