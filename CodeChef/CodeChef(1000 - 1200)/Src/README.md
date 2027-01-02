# CodeChef: 1000 to 1200 Difficulty Rating (Java)

Solutions to the CodeChef practice course for the **1000 to 1200 difficulty rating** range, written in Java.

This follows my 500 to 1000 folder, which is finished. Here the problems need more than one idea at a time: loops over strings and arrays, counters that reset, and early exits.

**Status:** In progress

**Solved:** 30 problems

---

## Problems

| # | Problem | File | Rating | Concept |
|---|---------|------|--------|---------|
| 1 | Easy Pronunciation | EasyPronunciation.java | 1000 | Counting a run of consecutive consonants, resetting the counter on a vowel, early exit with `break` |
| 2 | ATM Machine | ATMMachine.java | 1001 | Running balance: subtract each withdrawal while enough remains; a failed withdrawal leaves the balance unchanged |
| 3 | TCS Examination | TCSExamination.java | 1006 | Tie-breaking in order: compare totals, then DSA, then TOC, otherwise a tie |
| 4 | Adjacent Sum Parity | AdjacentSumParity.java | 1013 | The cyclic parity sums always XOR to 0, so a valid array exists only if the number of 1s is even |
| 5 | Candies | Candies.java | 1018 | Frequency counting: no value may appear 3 or more times |
| 6 | Chef Diet | ChefDiet.java | 1025 | Running total simulation; record the first day the stored protein falls short |
| 7 | Break the Stick | BreakTheStick.java | 1026 | Parity observation: an odd length can never produce an even piece |
| 8 | Encoding Message | EncodingMessage.java | 1027 | Pair swapping plus an alphabet mirror with `char` arithmetic |
| 9 | Bear and Candies 123 | BearAndCandies123.java | 1028 | Simulation of alternating turns against cumulative limits |
| 10 | Elections in Chefland 2 | ElectionsInChefland2.java | 1034 | Majority check with an if/else-if chain |
| 11 | Chef and Two Strings | ChefandTwoStrings.java | 1036 | Min and max difference with a wildcard `?` |
| 12 | Card Removal | CardRemoval.java | 1039 | Frequency counting: answer is `n` minus the highest frequency |
| 13 | Even-tual Reduction | EventualReduction.java | 1040 | Parity of letter counts: the whole string can be erased only if every letter appears an even number of times |
| 14 | Zero String | ZeroString.java | 1042 | Comparing two strategies and taking the smaller count: delete every 1, or flip once and delete the original 0s |
| 15 | Airline Restrictions | AirlineRestrictions.java | 1042 | Try each bag as the carried one: the other two checked in must sum to at most `D`, and the carried bag must weigh at most `E` |
| 16 | Odd Pairs | OddPairs.java | 1044 | Parity counting: a sum is odd only when one number is odd and the other even, so the answer is `2 * odd * even` for ordered pairs. A `long` avoids overflow at N = 10⁹. |
| 17 | Chef and his Students | ChefAndHisStudents.java | 1047 | Pattern counting: after everyone turns around, a pair talking to each other was `<>` in the original string, so count adjacent `<>` pairs |
| 18 | End Sorted | EndSorted.java | 1049 | Index arithmetic: moving `1` to the front costs its index, moving `N` to the end costs its distance from the last position, and if `1` starts to the right of `N` one swap does both jobs, so subtract 1 |
| 19 | Prime Reversal | PrimeReversal.java | 1053 | Observation: reversing a length-2 substring swaps adjacent characters, so `A` can be rearranged freely and the answer is YES only when both strings have the same number of 1s |
| 20 | Hungry Ashish | HungryAshish.java | 1064 | Priority order: pizza if X ≥ Y, else burger if X ≥ Z, else nothing |
| 21 | Mask Policy | MaskPolicy.java | 1064 | Using Math.min so calculate Lowest possiable output |
| 22 | Counting Problem | CountingProblem.java | 1065 | Use parity: a valid partition exists if the array contains an even number of odd elements, at least two. |
| 23 | Tanu and Head-bob | TanuAndHeadBob.java | 1065 | Classify using character presence: `I` means INDIAN, otherwise `Y` means NOT INDIAN, and neither means NOT SURE. |
| 24 | Pseudo Sorted Array | PseudoSortedArray.java | 1067 | Count descending adjacent pairs; if exactly one exists, verify that swapping it satisfies both neighboring boundary conditions. |
| 25 | Prime Generator | PrimeGenerator.java | 1620 | Use a base Sieve of Eratosthenes and a Segmented Sieve to generate primes within a given range efficiently. |
| 26 | Equalize AB  | EqualizeAB.java | 1069   | Determine whether the absolute difference between A and B is divisible by 2X, since each operation changes their difference by 2X. |
| 27 | Three Friends | ThreeFriends.java | 1070 | Determine whether one given magnitude equals the sum of the other two, allowing signed differences to sum to zero. |
| 28 | The Attack of Queen | TheAttackOfQueen.java | 1071 | Count all attacked cells using horizontal, vertical, and four diagonal directions with boundary-based minimum calculations. |
| 29 | Covid and Theatre Tickets | CovidAndTheatreTickets.java | 1077 | Calculate maximum tickets by selecting alternate rows and alternate seats within each selected row. |
| 30 | Digit Sum Parities | DigitSumParities.java | 1077 | Calculate digit sums of consecutive candidates and select the smallest number whose digit-sum parity differs from the original. |
| 31 | Magician versus Chef | MagicianVersusChef.java | 1088 | Track the coin's current position and update it whenever a swap involves its box. |
| 32 | Far Away | FarAway.java | 1090 | Maximize each element's contribution by choosing the farther endpoint (1 or M), then accumulate the distances. |
| 33 | Group Assignment | GroupAssignment.java | 1092 | Count the frequency of each preferred group size using a frequency array or HashMap, then check whether each frequency is divisible by its corresponding group size. | 
| 34 | Uncle Johny | UncleJohny.java | 1093 | Capture the original song length, sort the playlist using Bubble Sort, then use Binary Search to find its new position. |
| 35 | That Is My Score! | ThatIsMyScore.java | 1094 | Track the maximum score for each of the 8 scorable problems using an array, then sum all stored maximum scores. |
New rows are added in batches, only for problems marked solved on CodeChef.
---

## Concepts practised

- Walking through a string with `charAt`
- Counting a run and resetting it when the pattern breaks
- Frequency counting with an array indexed by value
- Simulating alternating turns and running totals
- Reasoning about parity instead of simulating
- `char` arithmetic for shifts and alphabet mirroring
- Minimum and maximum bounds when some inputs are unknown (wildcards)
- Conditional chains for majorities and tie-breaking
- Comparing a few candidate strategies and keeping the minimum
- Finding the simplest move an operation includes, then reasoning from it (here, adjacent swaps)


This list grows only when a new idea comes up, not with every problem.

---

## How I work on each problem

1. Read the constraints first, since they hint at the expected approach.
2. Solve it, then trace the sample inputs by hand.
3. Clean it up: names that match the problem, no redundant conditions, no magic numbers, consistent formatting.
4. Check for hidden risks (boundary values, `int` overflow, output casing).
5. Add the row to the table once the problem is marked solved.

---

## Code style

- Class and file names in `PascalCase` that match the problem name
- Variable names that say what they hold
- Output format is kept consistent within a file (`Yes` / `No`)
- Formatted with IntelliJ's reformat command before committing

---

## Running a solution

Each file has its own `main` method and reads from standard input.

```bash
javac src/EasyPronunciation.java
java -cp src EasyPronunciation
```

In IntelliJ, use the green run arrow next to `main`.

---

## Notes

- Problems are CodeChef's, linked by title on the platform. This repo only holds my own solutions.
- Related folders in this repo: CodeChef (500 to 1000), LeetCode, HackerRank.
