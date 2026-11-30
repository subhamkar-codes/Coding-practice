# CodeChef: 500 to 1000 Difficulty Rating (Java)

Solutions to the CodeChef practice course for the **500 to 1000 difficulty rating** range, written in Java.

This follows my earlier folder, which covered the 500-rated warm-up set. Here the problems get slightly harder: more conditions, arithmetic edge cases, and early loop and array work.

**Status: Completed.** The free problems in this range go up to about 800 rating, and I have solved all of them, so I'm stopping CodeChef practice here. My practice now continues on LeetCode (see the LeetCode folder in this repo).

**Solved:** 91 problems

---

## Problems

| # | Problem | File | Rating | Concept |
|---|---------|------|--------|---------|
| 1 | Greater Average | GreaterAverage.java | 500 | Average of two values, int vs double division, strict inequality |
| 2 | Subscriptions | Subscriptions.java | 504 | Ceiling division using only integers |
| 3 | Janmansh and Assignments | JanmanshAndAssignments.java | 513 | Comparing a finish time with a deadline, `<=` boundary |
| 4 | Exams | Exams.java | 519 | Percentage threshold, integer vs double comparison |
| 5 | Chef in his Office | ChefInHisOffice.java | 532 | Weekly total arithmetic |
| 6 | Mahasena | Mahasena.java | 720 | Counting even and odd values in an array, comparing counts |
| 7 | CRED Coins | CREDCoins.java | 539 | Integer division, bags from a coin total |
| 8 | Water Filling | WaterFilling.java | 541 | Counting empty bottles, simplifying branch conditions |
| 9 | Sale Season | SaleSeason.java | 541 | Tiered discounts, boundary conditions with < and <= |
| 10 | Chefland Games | CheflandGames.java | 550 | Logical AND, checking that all conditions hold |
| 11 | Expert Setter | ExpertSetter.java | 561 | Percentage threshold, avoiding double |
| 12 | Chef and NextGen | ChefAndNextGen.java | 562 | Product comparison, int range |
| 13 | Sugarcane Juice Business | SugarcaneJuiceBusiness.java | 563 | Percentage arithmetic with integers |
| 14 | Count the Notebooks | CountTheNotebooks.java | 563 | Unit conversion, integer arithmetic |
| 15 | Chef and Candies | ChefAndCandies.java | 570 | Ceiling division with a zero-floor check |
| 16 | Car or Bike | CarOrBike.java | 571 | Three-way comparison |
| 17 | Is the Score Consistent | IsTheScoreConsistent.java | 572 | Values that can only increase, two conditions with && |
| 18 | The Three Topics | TheThreeTopics.java | 573 | Membership check with ||, single test case |
| 19 | Monopoly | Monopoly.java | 578 | Comparing each value with the sum of the others |
| 20 | Problems in your to-do list | ProblemsInYourToDoList.java | 580 | Counting values over a limit, resetting a counter per test case |
| 21 | Air Conditioner Temperature | AirConditionerTemperature.java | 584 | Overlapping ranges, max of lower bounds against an upper bound |
| 22 | Nearest Exit | NearestExit.java | 585 | Nearest of two ends, edge case at the midpoint |
| 23 | Reverse The Number | ReverseTheNumber.java | 420 | Reversing digits with `% 10` and `/ 10` |
| 24 | Good Program | GoodProgram.java | 593 | Divisibility check with `%` |
| 25 | Qualify the round | QualifyTheRound.java | 594 | Weighted score against a threshold |
| 26 | Sasta Shark Tank | SastaSharkTank.java | 592 | Comparing percentage valuations with integers, three-way comparison |
| 27 | Elections in Chefland | ElectionsInChefland.java | 604 | Counting values at or above a minimum, resetting a counter per test case |
| 28 | Minimum Cars required | MinimumCarsRequired.java | 608 | Ceiling division with integers |
| 29 | Test Score | TestScore.java | 610 | Divisibility check combined with an upper bound using `&&` |
| 30 | Jenga Night | JengaNight.java | 613 | Divisibility check for an even split |
| 31 | Bus Seat Numbering | BusSeatNumbering.java | 613 | Classifying a value into ranges with an `else if` chain |
| 32 | Discus Throw | DiscusThrow.java | 622 | Finding the maximum of three values |
| 33 | Maximise the Tastiness | MaximiseTheTastiness.java | 627 | `Math.max` on each pair, then summing |
| 34 | Watching Movies at 2x | WatchingMoviesAt2x.java | 628 | Time arithmetic with integer division, using the guarantee that Y is even |
| 35 | Police and Thief | PoliceAndThief.java | 639 | Distance between two points with `Math.max` and `Math.min` |
| 36 | Flip the cards | FlipTheCards.java | 641 | Minimum of two counts |
| 37 | Bath in Winters | BathInWinters.java | 643 | Integer division for "how many fit" |
| 38 | Finding Shoes | FindingShoes.java | 646 | Clamping a value at zero with `Math.max(0, ...)` |
| 39 | Small factorials | SmallFactorials.java | 420 | `BigInteger` for values that overflow `long` |
| 40 | Mario and Transformation | MarioAndTransformation.java | 649 | Repeating cycle of length 3 with `%` |
| 41 | Mario and Bullet | MarioAndBullet.java | 650 | Time from distance and speed, clamping at zero with `Math.max(0, ...)` |
| 42 | Chess Ratings | ChessRatings.java | 651 | Ceiling division with integers |
| 43 | Complementary Strand in a DNA | ComplementaryStrandInADNA.java | 660 | Character mapping with `StringBuilder` |
| 44 | Chef and Water Bottles | ChefAndWaterBottles.java | 662 | Integer division capped by a limit |
| 45 | Candy Distribution | CandyDistribution.java | 668 | Divisibility plus an even-share check with `%` |
| 46 | The Last Levels | TheLastLevels.java | 679 | Counting breaks between groups of 3, with no break after the last level |
| 47 | Blackjack | Blackjack.java | 681 | Finding a missing value, using the constraints to skip a bound check, with a helper method |
| 48 | Fill Candies | FillCandies.java | 681 | Ceiling division with integers |
| 49 | Finding Square Roots | FindingSquareRoots.java | 420 | `Math.sqrt` with an `(int)` cast to round down |
| 50 | X Jumps | XJumps.java | 686 | Quotient for big jumps, remainder for single steps |
| 51 | Chessboard Distance | ChessboardDistance.java | 690 | Max of two absolute differences |
| 52 | Valentine is Coming | ValentineIsComing.java | 691 | Plain integer division |
| 53 | It is My Serve | ItIsMyServe.java | 691 | Pair up turns with `/ 2`, then check parity with `%` |
| 54 | Water Mixing | WaterMixing.java | 694 | Direction decides which limit applies |
| 55 | Weights | Weights.java | 697 | Check single weights, pairs, and the sum of all three |
| 56 | Chef and his Apps | ChefAndHisApps.java | 702 | Free space first, then delete the larger app; constraints guarantee two deletions always suffice |
| 57 | Chef Eren | ChefEren.java | 706 | Count odd and even positions with `(n + 1) / 2` and `n / 2` |
| 58 | Minimum number of coins | MinimumNumberOfCoins.java | 711 | -1 unless divisible by 5, otherwise use as many 10s as possible |
| 59 | Airlines | Airlines.java | 712 | Ceiling division for planes needed, clamped at zero |
| 60 | Self Defence Training | SelfDefenceTraining.java | 716 | Count values inside an inclusive range with `&&` |
| 61 | Cup Finals | CupFinals.java | 716 | Compare the gap between two values to a limit |
| 62 | Too many Floors | TooManyFloors.java | 717 | Map a room number to its floor with integer division, then take the difference |
| 63 | Speed Limit Test | SpeedLimitTest.java | 718 | Compare speeds by cross-multiplying instead of dividing |
| 64 | Decrement OR Increment | DecrementORIncrement.java | 520 | Divisibility check with `%` |
| 65 | A or B | AOrB.java | 728 | Try both attempt orders, compute the total for each, take the larger |
| 66 | Second Largest | SecondLargest.java | 520 | Find the middle of three values |
| 67 | Pass or Fail | PassOrFail.java | 730 | Score is 3 per correct minus 1 per wrong, compare to the pass mark |
| 68 | Cyclic Quadrilateral | CyclicQuadrilateral.java | 735 | Opposite angles must sum to 180 |
| 69 | Too many items | TooManyItems.java | 738 | Ceiling division with integers |
| 70 | Chef Fantasy 11 | ChefFantasy11.java | 739 | Ordered pairs from n players: n * (n - 1) |
| 71 | Building Race | BuildingRace.java | 739 | Compare arrival times of two climbers |
| 72 | Chef and Races | ChefAndRaces.java | 745 | Count Chef's races that don't clash with the rival's |
| 73 | Endless Appetizers | EndlessAppetizers.java | 752 | Extra sticks from the payout, then ceiling division by plate size |
| 74 | Presents for Cheffina | PresentsForCheffina.java | 757 | Every group of 5 gifts costs 4 coins |
| 75 | Small Factorial | SmallFactorial.java | 700 | Factorial with a loop |
| 76 | Possible Victory | PossibleVictory.java | 769 | Best case: all remaining balls score 6 |
| 77 | Chef And Operators | ChefAndOperators.java | 520 | Three-way comparison with if / else if / else |
| 78 | Dracula Eats | DraculaEats.java | 763 | Count Tuesdays in n days with integer division |
| 79 | Mutated Minions | MutatedMinions.java | 970 | Count values divisible by 7 after adding K |
| 80 | Reach fast | ReachFast.java | 777 | Ceiling division of the distance by the step size |
| 81 | Single-use Attack | SingleUseAttack.java | 777 | One special attack, then ceiling division of the rest |
| 82 | Get Lowest Free | GetLowestFree.java | 778 | Total minus the smallest price |
| 83 | Minimum number of Flips | MinimumNumberOfFlips.java | 781 | Odd length is impossible, otherwise half the absolute sum |
| 84 | Binary Battles | BinaryBattles.java | 786 | Count rounds by halving, breaks are one fewer |
| 85 | Best of Two | BestOfTwo.java | 789 | Score is the sum of the two highest rolls |
| 86 | Degree of Polynomial | DegreeOfPolynomial.java | 793 | Last index with a nonzero coefficient |
| 87 | Recent contest problems | RecentContestProblems.java | 793 | Count one code, subtract from n for the other |
| 88 | Primality Test | PrimalityTest.java | 850 | Trial division up to the square root |
| 89 | The Cooler Dilemma 2 | TheCoolerDilemma2.java | 798 | Largest whole number of months that costs strictly less than the purchase price |
| 90 | The Lead Game | TheLeadGame.java | 1190 | track the running totals and the largest lead |
| 91 | The Cooler Dilemma 2 | TheCoolerDilemma2.java | 798 | largest whole number of months that costs strictly less than the purchase price |
Rows were added in batches, only for problems marked solved on CodeChef.

---

## Concepts practised

- Reading `T` test cases with `Scanner` and a `for` loop
- `if / else` with strict (`>`) and inclusive (`>=`, `<=`) boundaries
- Integer division and ceiling division, `(n + k - 1) / k`
- Why integer comparisons are safer than `double` comparisons
- Naming values (`int fullDays = 4;`) instead of leaving magic numbers in expressions
- Maximum and minimum with `Math.max` and `Math.min`
- Clamping a value at zero
- Big numbers with `BigInteger`
- Repeating cycles with the modulo operator
- Building strings with `StringBuilder`
- Splitting logic into a helper method outside `main`
- Built-in math functions with casts
- Counting odd and even positions with `n / 2` and `(n + 1) / 2`

This list grew only when a new idea came up, not with every problem.

---

## How I worked on each problem

1. Read the constraints first, since they hint at the expected approach.
2. Solve it, then trace the sample inputs by hand.
3. Clean it up: variable names that match the problem, no redundant conditions, `Math.min` / `Math.max` where they fit, and consistent formatting.
4. Check for hidden risks (precision with `double`, boundary values, `int` overflow).
5. Add the row to the table once the problem is marked solved.

---

## Code style

- Class and file names in `PascalCase` that match the problem name
- Variable names taken from the problem statement (`n`, `x`, `y`, `z`, or descriptive names)
- Output format is kept consistent within a file (`Yes` / `No`)
- Formatted with IntelliJ's reformat command before committing

---

## Running a solution

Each file has its own `main` method and reads from standard input.

```bash
javac src/GreaterAverage.java
java -cp src GreaterAverage
```

In IntelliJ, use the green run arrow next to `main`.

---

## Notes

- Problems are CodeChef's, linked by title on the platform. This repo only holds my own solutions.
- Some early solutions use `double` where integers are enough. I'm rewriting those with integer-only versions as I learn why.
- This folder is closed: the free problems in the 500 to 1000 range (up to about 800 rating) are done, and no further rows will be added.
- Related folders in this repo: CodeChef (500 difficulty rating), LeetCode, HackerRank.
