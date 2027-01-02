# LeetCode Solutions (Java)

Solutions to LeetCode problems, solved in Java while building problem-solving skills for DSA.

## Solved Problems

| # | Problem | File | Difficulty | Approach |
|---|---|---|---|---|
| 1 | Two Sum | `solutions/src/P0001_TwoSum.java` | Easy | Brute force: check every pair `(i, j)` with `j > i`. O(n²) time, O(1) extra space. |
| 9 | Palindrome Number | `solutions/src/P0009_PalindromeNumber.java` | Easy | Reverse the digits using `% 10` and `/ 10` without converting to a string, then compare with the original. Negative values return false. A `long` holds the reversed value to avoid overflow. O(log n) time, O(1) space. |
| 13 | Roman to Integer | `solutions/src/P0013_RomanToInteger.java` | Easy | Use a HashMap from symbols to values. Scan left to right, subtracting when the next symbol is larger and adding otherwise. O(n) time, O(1) space. |
| 14 | Longest Common Prefix | `solutions/src/P0014_LongestCommonPrefix.java` | Easy | Find the shortest string length, then compare characters column by column until a mismatch. O(n·m) time, where n is the number of strings and m is the shortest length; O(1) extra space, excluding the returned prefix. |
| 20 | Valid Parentheses | `solutions/src/P0020_ValidParentheses.java` | Easy | Use a stack: push opening brackets and check each closing bracket against the top. The string is valid if the stack is empty at the end. O(n) time, O(n) space. |
| 21 | Merge Two Sorted Lists | `solutions/src/P0021_MergeTwoSortedLists.java` | Easy | Iteratively merge with two pointers and a `tail`, reusing the existing nodes. O(n + m) time, O(1) extra space. |
| 26 | Remove Duplicates from Sorted Array | `solutions/src/P0026_RemoveDuplicatesFromSortedArray.java` | Easy | Use two pointers in place: keep the last unique value at `i`, scan with `j`, and copy each new value forward. O(n) time, O(1) space. |
| 27 | Remove Element | `solutions/src/P0027_RemoveElement.java` | Easy | Use read and write pointers. Copy each non-`val` element forward in place. O(n) time, O(1) space. |
| 28 | Find the Index of the First Occurrence in a String | `solutions/src/P0028_FindTheIndexOfTheFirstOccurrenceInAString.java` | Easy | Try each possible start index and compare characters until a mismatch or full match. O(n·m) time, where n is the haystack length and m is the needle length; O(1) extra space. |
| 35 | Search Insert Position | `solutions/src/P0035_SearchInsertPosition.java` | Easy | Binary search the sorted array. If the target is absent, return the left boundary as its insertion index. O(log n) time, O(1) space. |
| 58 | Length of Last Word | `solutions/src/P0058_LengthOfLastWord.java` | Easy | Scan from the end, skip trailing spaces, then count characters until the preceding space. O(n) time, O(1) space. |
| 66 | Plus One | `solutions/src/P0066_PlusOne.java` | Easy | Scan from the end, turning 9s into 0s and carrying. If every digit was 9, return a new array with a leading 1. O(n) time and O(n) space in the all-9s case. |
| 67 | Add Binary | `solutions/src/P0067_AddBinary.java` | Easy | Add bits from right to left with a carry. Append each result bit to a `StringBuilder`, then reverse it. O(max(n, m)) time and O(max(n, m)) space for the result. |
| 69 | Sqrt(x) | `solutions/src/P0069_Sqrt_x.java` | Easy | Binary search for the largest value where `mid <= x / mid`; division avoids overflow from `mid * mid`. O(log x) time, O(1) space. |
| 70 | Climbing Stairs | `solutions/src/P0070_ClimbingStairs.java` | Easy | Iterative DP: track the previous two counts in `a` and `b`, update them in one pass, and return `b`. O(n) time, O(1) space. |
| 83 | Remove Duplicates from Sorted List | `solutions/src/P0083_RemoveDuplicatesFromSortedList.java` | Easy | Traverse once with `current`. If adjacent nodes have equal values, skip the duplicate with `current.next = current.next.next`; otherwise, advance `current`. O(n) time, O(1) extra space. |
| 88 | Merge Sorted Array | `solutions/src/P0088_MergeSortedArray.java` | Easy | Merge from the back with three pointers, so no unread element of `nums1` is overwritten. Then copy any leftover `nums2` elements. O(m+n) time, O(1) extra space. |
| 94 | Binary Tree Inorder Traversal | solutions/src/P0094_BinaryTreeInorderTraversal.java | Easy | Recursive DFS: visit the left subtree, then the node, then the right subtree, collecting values into a shared list. O(n) time, O(h) space for the recursion stack. |
| 100 | Same Tree | solutions/src/P0100_SameTree.java | Easy | Recursive DFS on both trees together: both null is true, only one null or different values is false, otherwise both subtrees must match. O(n) time, O(h) space for the recursion stack. |
| 101 | Symmetric Tree | solutions/src/P0101_SymmetricTree.java | Easy | Recursive helper compares two subtrees as mirrors: outer pair (left.left, right.right) and inner pair (left.right, right.left). O(n) time, O(h) space for the recursion stack. |
| 104 | Maximum Depth of Binary Tree | `solutions/src/P0104_MaximumDepth.java` | Easy | Recursive DFS: an empty node has depth 0, otherwise the depth is 1 plus the larger of the two subtree depths. O(n) time, O(h) space for the recursion stack. |
| 110 | Balanced Binary Tree | `solutions/src/P0110_BalancedBinaryTree.java` | Easy | Recursive DFS that returns each subtree's height, or -1 if any subtree is unbalanced. At each node, check that the heights differ by at most 1. One pass: O(n) time, O(h) space for the recursion stack. |
| 111 | Minimum Depth of Binary Tree | `solutions/src/P0111_MinimumDepthOfBinaryTree.java` | Easy | Recursive DFS: an empty node has depth 0. If one child is missing, follow only the other child, because a missing child is not a leaf. Otherwise take 1 plus the smaller depth. O(n) time, O(h) space for the recursion stack. |
| 112 | Path Sum |`solutions/src/P0112_PathSum.java` | Easy |  Recursion (DFS): subtract each node's value from the target and check at the leaf |
| 118 | Pascal's Triangle | `solutions/src/P0118_PascalsTriangle.java` | Easy | Build each row from the previous row: the ends are 1, each middle value is the sum of the two above it |
| 119 | Pascal's Triangle II | `solutions/src/P0119_PascalsTriangleII.java` | Easy | Build the row in place, updating from right to left so each value still reads the old one |
| 121 | Best Time to Buy and Sell Stock | `solutions/src/P0121_BestTimeToBuyAndSellStock.java` | Easy | Two pointers: move the buy pointer to any lower price, otherwise update the best profit |
| 125 | Valid Palindrome | `solutions/src/P0125_ValidPalindrome.java` | Easy | Filter `s` into a `StringBuilder` keeping only lowercase letters and digits, then compare with two pointers from both ends. O(n) time, O(n) space. |
| 136 | Single Number | `solutions/src/P0136_SingleNumber.java` | Easy | XOR every element into `result`: equal pairs cancel to 0, leaving the single value. O(n) time, O(1) space. |
| 141 | Linked List Cycle | `solutions/src/P0141_LinkedListCycle.java` | Easy | Floyd's cycle detection: `slow` moves 1 step and `fast` moves 2. If they ever meet there is a cycle; if `fast` reaches null there is none. O(n) time, O(1) space. |
| 144 | Binary Tree Preorder Traversal | `solutions/src/P0144_BinaryTreePreorderTraversal.java` | Easy | Recursive DFS: add the node's value first, then recurse left, then right, collecting into a shared list. O(n) time, O(h) space for the recursion stack. |
| 145 | Binary Tree Postorder Traversal | `solutions/src/P0145_BinaryTreePostorderTraversal.java` | Easy | Recursive DFS: recurse left, then right, then add the node's value, collecting into a shared list. O(n) time, O(h) space for the recursion stack. |
| 160 | Intersection of Two Linked Lists | `solutions/src/P0160_IntersectionOfTwoLinkedLists.java` | Easy | Two pointers: each walks its own list, then switches to the other list's head. Both travel the same total length, so they meet at the intersection, or both hit null if there is none. O(m + n) time, O(1) space. |
| 168 | Excel Sheet Column Title | `solutions/src/P0168_ExcelSheetColumnTitle.java` | Easy | Bijective base-26: subtract 1 each step so A-Z map to 0-25, take `% 26` for the letter, divide by 26, then reverse the builder. O(log n) time, O(log n) space for the result. |
| 169 | Majority Element | `solutions/src/P0169_MajorityElement.java` | Easy | Boyer-Moore voting: keep a candidate and a count, +1 for a match and -1 for a mismatch, and pick a new candidate when the count hits 0. The majority element survives the cancelling. O(n) time, O(1) space. |
| 171 | Excel Sheet Column Number | `solutions/src/P0171_ExcelSheetColumnNumber.java` | Easy | Base-26 accumulation: scan left to right, map each letter to 1-26 with `charAt(i) - 'A' + 1`, and update `result = result * 26 + letterValue`. O(n) time, O(1) space. |
| 4139 | Longest Subsequence With Prime Differences I | `solutions/src/P4139_LongestSubsequenceWithPrimeDifferencesI.java` | Easy | DP over pairs, with a trial-division primality check on the index gap. Worked out with AI assistance; I'm re-solving it independently. |
| 4141 | Longest Subsequence With Prime Differences II | `solutions/src/P4141_LongestSubsequenceWithPrimeDifferencesII.java` | Medium | Sieve of Eratosthenes up to `max - min` to mark primes, then DP over pairs: `dp[i]` is the longest good subsequence ending at `i`, updated from every earlier `j` where `abs(nums[i] - nums[j])` is prime. Algorithm worked out with AI assistance; I'm re-solving it independently. O(n² + M log log M) time and O(n + M) space, where M = `max - min`. |
| 190 | Reverse Bits | `solutions/src/P0190_ReverseBits.java` | Easy | Extract the 32 bits of `n` into an array with `n & 1` and `n >>> 1`, then rebuild the number with the bits in reverse order. O(1) time and O(1) space, since the array is always 32 long. |
| 191 | Number of 1 Bits | `solutions/src/P0191_NumberOf1Bits.java` | Easy | Test the lowest bit with `n & 1`, shift right with `>>>`, and count the 1s until `n` becomes 0. O(1) time (at most 32 iterations), O(1) space. |
| 202 | Happy Number | `solutions/src/P0202_HappyNumber.java` | Easy | Repeatedly replace `n` with the sum of the squares of its digits, storing every value in a `HashSet`. Reaching 1 means happy; seeing a value twice means a cycle that never reaches 1. |
| 203 | Remove Linked List Elements | `solutions/src/P0203_RemoveLinkedListElements.java` | Easy | Walk the list with `prev` and `curr`. Unlink a matching node by pointing `prev.next` past it, handling a matching head separately by moving `head` forward. O(n) time, O(1) space. |
| 205 | Isomorphic Strings | `solutions/src/P0205_IsomorphicStrings.java` | Easy | Keep two HashMaps, `s` to `t` and `t` to `s`, and walk both strings together. Return false if either mapping contradicts an earlier one, or if the lengths differ. O(n) time, O(1) space for a fixed character set. |
| 206 | Reverse Linked List | `solutions/src/P0206_ReverseLinkedList.java` | Easy | Walk the list with `prevNode` and `currNode`, saving the next node, pointing `currNode.next` back at `prevNode`, then moving both forward; `prevNode` ends as the new head. O(n) time, O(1) space. |
| 217 | Contains Duplicate | `solutions/src/P0217_ContainsDuplicate.java` | Easy | Add each value to a `HashSet` as I loop. If `add` returns false, the value was already seen, so return true. If the loop ends, return false. O(n) time, O(n) space. |
| 219 | Contains Duplicate II | `solutions/src/P0219_ContainsDuplicateII.java` | Easy | Store each value's latest index in a `HashMap`. When a value repeats, if the gap between the two indices is at most `k`, return true. Otherwise replace the stored index with the current one. O(n) time, O(n) space. |
| 225 | Implement Stack using Queues | `solutions/src/P0225_ImplementStackUsingQueues.java` | Easy | Keep one queue. On push, add the value to the back, then move the **n - 1** older elements from front to back so the newest is at the **front**. Pop and top read the **front**. O(**n**) push, O(**1**) pop/top/empty. |
| 226 | Invert Binary Tree | `solutions/src/P0226_InvertBinaryTree.java` | Easy | Use recursive preorder traversal to swap the left and right child references at every node. No extra collection required. O(**n**) time, O(**h**) auxiliary space due to the recursion stack. |
| 228 | Summary Ranges | `solutions/src/P0228_SummaryRanges.java` | Easy | Use three pointers to track the start, end, and next element of consecutive ranges. Handle single-element ranges separately. O(**n**) time, O(**1**) auxiliary space. |
| 231 | Power of Two | `solutions/src/P0231_PowerOfTwo.java` | Easy | Check whether a positive integer contains exactly one set bit using `n & (n - 1)`. Reject non-positive values to handle zero and negative integers. O(**1**) time and O(**1**) space. |
| 232 | Implement Queue using Stacks | `solutions/src/P0232_ImplementQueueUsingStacks.java` | Easy | Implement a FIFO queue using two stacks. Transfer elements from the input stack to the output stack only when the output stack is empty, preserving queue order. O(**1**) amortized time per operation and O(**n**) space. |
| 234 | Palindrome Linked List | `solutions/src/P0234_PalindromeLinkedList.java` | Easy | Guided solve, independent reattempt pending |
| 242 | Valid Anagram | `solutions/src/P0242_ValidAnagram.java` | Easy | Array, String, Hash Table, Sorting |
| 257 | Binary Tree Paths | `solutions/src/P0257_BinaryTreePaths.java` | Easy | Tree, DFS, Backtracking, String |
| 258 | Add Digits | `solutions/src/P0258_AddDigits.java` | Easy | Math, Number Theory, Digital Root |
| 263 | Ugly Number | `solutions/src/P0263_UglyNumber.java` | Easy | Math, Number Theory |
| 268 | Missing Number | `solutions/src/P0268_MissingNumber.java` | Easy | Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting |
| 278 | First Bad Version | `solutions/src/P0278_FirstBadVersion.java` | Easy | Binary Search, Interactive |
| 1796 | Second Largest Digit in a String | `solutions/src/P1796_SecondLargestDigitInAString.java` | Easy | String |

## File Structure


Each file is named `P<number>_<ProblemName>.java`. The `P` prefix lets the class name start with a letter, as Java requires.

Files can include a `main` method with `Scanner` input for local testing and a problem-specific solution class. For LeetCode, submit the required method in the expected `Solution` class format; the local `main` method and input prompts are not needed there.

## Concepts Practiced

- Arrays and index handling
- Brute force and nested loops
- Reading input with `Scanner`
- HashMap lookups
- String traversal with `charAt` and `substring`
- Early exits from loops
- Stacks and matching bracket pairs
- Linked lists and reference manipulation
- Two-pointer techniques
- In-place array modification
- Binary addition, carry handling, `StringBuilder`, and reversing
- Binary search and integer square root
- Avoiding integer overflow with safe comparisons
- Binary tree traversal with recursion
- Comparing two binary trees node by node with recursion
- Checking symmetry by pairing mirrored nodes
- Dynamic programming with a rolling two-value state (Fibonacci recurrence)
- Computing tree height with recursion (1 + max of the two subtrees)
- Using a sentinel return value to carry both a height and a failure signal in one recursive pass
- Handling the one-child case so a null subtree isn't mistaken for a leaf
- Converting letters to numbers with `char` arithmetic and base-26 accumulation
- Bit manipulation: extracting bits with `& 1` and unsigned shifts with `>>>`
- Reversing links in place with three pointers (previous, current, next)
- Backtracking with a shared `StringBuilder`: save the previous path length, explore recursively, then restore the path with `setLength`
- Building root-to-leaf tree paths using preorder DFS and storing completed paths at leaf nodes
- Lower-bound Binary Search on a monotonic predicate (finding the first position where a condition becomes true)
- Single-pass tracking of the two largest distinct values using O(1) auxiliary space

## Tech

- Language: Java
- IDE: IntelliJ IDEA

## Notes

The Approach column records each method and its time and space complexity. When I find a better solution to a problem, I update its row.

*Built while balancing college coursework and daily coding practice.*
