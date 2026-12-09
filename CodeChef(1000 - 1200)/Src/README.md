# CodeChef: 1000 to 1200 Difficulty Rating (Java)

Solutions to the CodeChef practice course for the **1000 to 1200 difficulty rating** range, written in Java.

This follows my 500 to 1000 folder, which is finished. Here the problems need more than one idea at a time: loops over strings and arrays, counters that reset, and early exits.

**Status:** In progress

**Solved:** 1 problem

---

## Problems

| # | Problem | File | Rating | Concept |
|---|---------|------|--------|---------|
| 1 | Easy Pronunciation | EasyPronunciation.java | 1000 | Counting a run of consecutive consonants, resetting the counter on a vowel, early exit with `break` |
| 2 | ATM Machine | ATMMachine.java | 1001 | Running balance: subtract each withdrawal while enough remains; a failed withdrawal leaves the balance unchanged |
| 3 | TCS Examination | TCSExamination.java | 1006 | Tie-breaking in order: compare totals, then DSA, then TOC, otherwise a tie |
| 4 | Adjacent Sum Parity | AdjacentSumParity.java | 1013 | The cyclic parity sums always XOR to 0, so a valid array exists only if the number of 1s is even |
| 5 | Candies | 1018 | Frequency counting (no value may appear 3+ times) | [Candies.java](Candies.java) |
| 6 | Chef Diet | 1025 | Running total / simulation | [ChefDiet.java](ChefDiet.java) |
| 7 | Break the Stick | 1026 | Parity observation (math, no simulation) | [BreakTheStick.java](BreakTheStick.java) |
| 8 | Encoding Message | 1027 | String manipulation (pair swap + alphabet mirror) | [EncodingMessage.java](EncodingMessage.java) |
| 9 | Bear and Candies 123 | 1028 | Simulation (alternating turns, cumulative limits) | [BearAndCandies123.java](BearAndCandies123.java) |
| 10 | Elections in Chefland 2 | 1034 | Conditionals (majority check with if/else-if) | [ElectionsInChefland2.java](ElectionsInChefland2.java) |
| 11 | Chef and Two Strings | 1036 | String comparison (min/max difference with wildcard '?') | [ChefandTwoStrings.java](ChefandTwoStrings.java) |
| 12 | Card Removal | 1039 | Frequency counting (answer = n - highest frequency) | [CardRemoval.java](CardRemoval.java) |


New rows are added in batches, only for problems marked solved on CodeChef.

---

## Concepts practised

- Walking through a string with `charAt`
- Counting a run and resetting it when the pattern breaks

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
