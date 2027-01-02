---
tags: [dsa, pattern/smartsheet-prep]
status: learning
last_revised: 2026-12-30
---

# Smartsheet Prep

← [[22-Smartsheet-Prep/00-Index|Index]]

**22 problems in 4 days, then a timed mock on day 5.** Days 1 to 3 cover every reported or listed question. Day 4 is extra.

> [!warning] What the sources mean
> - **Reported by a candidate:** from a first-hand post about a senior Smartsheet role. There are only 4.
> - **Listed by prep sites or search summaries:** less reliable.
> - **My pick:** not linked to Smartsheet, but it completes a pattern.
>
> Learn the pattern. Don't expect the exact same question.

## How to do each problem

1. Say the problem back in your own words and list the edge cases. **3 minutes.**
2. Explain a simple approach, then a better one. **5 minutes.**
3. Code it in Java, without autocomplete or AI. **12 minutes.**
4. Run the tests by hand, then say the time and space complexity. **5 minutes.**

Stuck at 15 minutes? Open the hint. Stuck at 25? Learn the solution, close it, and write it again from memory.

---

## Day 1 · Hashing and backtracking

### LC 49 · Group Anagrams · 🟡 Medium
[Link](https://leetcode.com/problems/group-anagrams/) · Confidence: –  
Pattern: Hashing
*Reported by a candidate*

You've solved this. Redo it from a blank editor, then **write the tests too**, because a candidate was asked for both.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `["eat","tea","tan","ate","nat","bat"]` gives 3 groups · `[""]` gives `[[""]]` · decide what `null` should do

> [!tip]- Hint
> Anagrams share something identical. Turn that into a map key. Sorting each word works; a count of 26 letters is faster.

> [!success]- Target complexity
> Sorted key: O(n · k log k). Count key: O(n · k). Space O(n · k). k = longest word.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/GroupAnagrams.java` · run: `java GroupAnagrams.java` from that folder (or F5 in Zed)


### LC 13 · Roman to Integer · 🟢 Easy
[Link](https://leetcode.com/problems/roman-to-integer/) · Confidence: –  
Pattern: Strings
*Reported by a candidate*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `"III"` = 3 · `"IV"` = 4 · `"MCMXCIV"` = 1994

> [!tip]- Hint
> Compare each symbol with the next one. When is a symbol subtracted instead of added?

> [!success]- Target complexity
> Time O(n), space O(1).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/RomanToInteger.java` · run: `java RomanToInteger.java` from that folder (or F5 in Zed)


### LC 78 · Subsets · 🟡 Medium
[Link](https://leetcode.com/problems/subsets/) · Confidence: –  
Pattern: Backtracking
*My pick to complete the pattern*

Do this first. It's the skeleton for the next two.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[1,2,3]` gives 8 subsets · `[]` gives `[[]]`

> [!tip]- Hint
> Every call holds a valid subset, so save it straight away. Then choose, recurse, undo. Save a **copy** of the list.

> [!success]- Target complexity
> Time O(n · 2ⁿ). Recursion depth O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/Subsets.java` · run: `java Subsets.java` from that folder (or F5 in Zed)


### LC 39 · Combination Sum · 🟡 Medium
[Link](https://leetcode.com/problems/combination-sum/) · Confidence: –  
Pattern: Backtracking
*Reported by a candidate*

You've solved this. Redo it and explain it out loud.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[2,3,6,7]`, target 7 gives `[[2,2,3],[7]]` · `[2]`, target 1 gives `[]`

> [!tip]- Hint
> A number can be reused. Which index do you pass to the next call so it stays available, without producing the same set in another order?

> [!success]- Target complexity
> Exponential. Recursion depth is at most target ÷ smallest number.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/CombinationSum.java` · run: `java CombinationSum.java` from that folder (or F5 in Zed)


### LC 40 · Combination Sum II · 🟡 Medium
[Link](https://leetcode.com/problems/combination-sum-ii/) · Confidence: –  
Pattern: Backtracking
*Reported by a candidate*

The follow-up a candidate got straight after Combination Sum.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[10,1,2,7,6,1,5]`, target 8 gives `[[1,1,6],[1,2,5],[1,7],[2,6]]` · `[2,5,2,1,2]`, target 5 gives `[[1,2,2],[5]]`

> [!tip]- Hint
> Sort first. Two changes from the last problem: the index you pass on, and skipping an equal number **at the same level** of the loop.

> [!success]- Target complexity
> Time O(n · 2ⁿ) worst case. Recursion depth O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/CombinationSumII.java` · run: `java CombinationSumII.java` from that folder (or F5 in Zed)


---

## Day 2 · Stacks, Kadane and heaps

### LC 20 · Valid Parentheses · 🟢 Easy
[Link](https://leetcode.com/problems/valid-parentheses/) · Confidence: –  
Pattern: Stack
*Listed by prep sites or search summaries*

In Java, use `ArrayDeque`, not `Stack`.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `"()[]{}"` true · `"([)]"` false · `"]"` false · `"("` false

> [!tip]- Hint
> The most recent open bracket must close first. Which structure gives you the most recent item?

> [!success]- Target complexity
> Time O(n), space O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/ValidParentheses.java` · run: `java ValidParentheses.java` from that folder (or F5 in Zed)


### LC 227 · Basic Calculator II · 🟡 Medium
[Link](https://leetcode.com/problems/basic-calculator-ii/) · Confidence: –  
Pattern: Stack
*Listed by prep sites or search summaries*

Close to how a spreadsheet evaluates a formula.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `"3+2*2"` = 7 · `" 3/2 "` = 1 · `"14-3/2"` = 13

> [!tip]- Hint
> Remember the **previous** operator. Push for + and −. For × and ÷, pop, calculate and push back. Sum at the end.

> [!success]- Target complexity
> Time O(n), space O(n). It can be done in O(1) space.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/BasicCalculatorII.java` · run: `java BasicCalculatorII.java` from that folder (or F5 in Zed)


### LC 53 · Maximum Subarray · 🟡 Medium
[Link](https://leetcode.com/problems/maximum-subarray/) · Confidence: –  
Pattern: Kadane
*Listed by prep sites or search summaries*

**Marked ❌ in your DSA index**, so give this one real attention.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[-2,1,-3,4,-1,2,1,-5,4]` = 6 · `[-1]` = -1 · `[-3,-2]` = -2

> [!tip]- Hint
> At each number, choose: extend the current run, or start again here?

> [!success]- Target complexity
> Time O(n), space O(1).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/MaximumSubarray.java` · run: `java MaximumSubarray.java` from that folder (or F5 in Zed)


### LC 347 · Top K Frequent Elements · 🟡 Medium
[Link](https://leetcode.com/problems/top-k-frequent-elements/) · Confidence: –  
Pattern: Heap
*Listed by prep sites or search summaries*

You've solved this. Redo it with the heap, as the next problem needs it.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[1,1,1,2,2,3]`, k = 2 gives `[1,2]` · `[1]`, k = 1 gives `[1]`

> [!tip]- Hint
> Count first. Then keep a min-heap of size k, or put numbers into buckets by frequency.

> [!success]- Target complexity
> Heap: O(n log k). Buckets: O(n). Space O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/TopKFrequentElements.java` · run: `java TopKFrequentElements.java` from that folder (or F5 in Zed)


### LC 692 · Top K Frequent Words · 🟡 Medium
[Link](https://leetcode.com/problems/top-k-frequent-words/) · Confidence: –  
Pattern: Heap
*Listed by prep sites or search summaries*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `["i","love","leetcode","i","love","coding"]`, k = 2 gives `["i","love"]` · check a tie in frequency

> [!tip]- Hint
> Same as the last one, but ties go alphabetically. In a min-heap the **worst** word sits on top, so the alphabetical part of the comparator is reversed.

> [!success]- Target complexity
> Time O(n log k), space O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/TopKFrequentWords.java` · run: `java TopKFrequentWords.java` from that folder (or F5 in Zed)


---

## Day 3 · Intervals, lists, trees and grids

### LC 56 · Merge Intervals · 🟡 Medium
[Link](https://leetcode.com/problems/merge-intervals/) · Confidence: –  
Pattern: Intervals
*Listed by prep sites or search summaries*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[[1,3],[2,6],[8,10]]` gives `[[1,6],[8,10]]` · `[[1,4],[4,5]]` gives `[[1,5]]` · `[[1,10],[2,3]]` gives `[[1,10]]`

> [!tip]- Hint
> Sort by start. Compare each interval with the last one you kept. Be careful when one sits fully inside another.

> [!success]- Target complexity
> Time O(n log n), space O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/MergeIntervals.java` · run: `java MergeIntervals.java` from that folder (or F5 in Zed)


### LC 206 · Reverse Linked List · 🟢 Easy
[Link](https://leetcode.com/problems/reverse-linked-list/) · Confidence: –  
Pattern: Linked list
*Listed by prep sites or search summaries*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** empty list · one node · `1→2→3` gives `3→2→1`

> [!tip]- Hint
> Three pointers: previous, current, next. Save next **before** you change the link.

> [!success]- Target complexity
> Time O(n), space O(1).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/ReverseLinkedList.java` · run: `java ReverseLinkedList.java` from that folder (or F5 in Zed)


### LC 98 · Validate Binary Search Tree · 🟡 Medium
[Link](https://leetcode.com/problems/validate-binary-search-tree/) · Confidence: –  
Pattern: Trees
*Listed by prep sites or search summaries*

The first test catches the classic mistake.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[5,4,6,null,null,3,7]` false · `[2,2,2]` false · a single node of `Integer.MAX_VALUE` true

> [!tip]- Hint
> Checking only a node's children isn't enough. Pass down the allowed minimum and maximum. Use `Long`, or `null` for no limit.

> [!success]- Target complexity
> Time O(n), space O(h). h = tree height.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/ValidateBinarySearchTree.java` · run: `java ValidateBinarySearchTree.java` from that folder (or F5 in Zed)


### LC 695 · Max Area of Island · 🟡 Medium
[Link](https://leetcode.com/problems/max-area-of-island/) · Confidence: –  
Pattern: Grid DFS
*Listed by prep sites or search summaries*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** all zeros = 0 · `[[1,1],[0,1]]` = 3 · `[[1,0],[0,1]]` = 1, as diagonals don't count

> [!tip]- Hint
> For each land cell, run DFS and return 1 + the areas from four directions. Mark a cell as visited **before** you move on.

> [!success]- Target complexity
> Time O(rows · cols), space O(rows · cols).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/MaxAreaOfIsland.java` · run: `java MaxAreaOfIsland.java` from that folder (or F5 in Zed)


### LC 8 · String to Integer (atoi) · 🟡 Medium
[Link](https://leetcode.com/problems/string-to-integer-atoi/) · Confidence: –  
Pattern: Strings
*Listed by prep sites or search summaries*

All about edge cases, so list them before you code.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `"   -42"` = -42 · `"4193 with words"` = 4193 · `"words"` = 0 · `"-91283472332"` = -2147483648

> [!tip]- Hint
> Go in order: spaces, sign, digits, stop. Check for overflow **before** you multiply by 10.

> [!success]- Target complexity
> Time O(n), space O(1).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/StringToIntegerAtoi.java` · run: `java StringToIntegerAtoi.java` from that folder (or F5 in Zed)


---

## Day 4 · Fill the gaps

### LC 207 · Course Schedule · 🟡 Medium
[Link](https://leetcode.com/problems/course-schedule/) · Confidence: –  
Pattern: Graph cycles
*My pick to complete the pattern*

Same idea as spotting a circular formula in a spreadsheet.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** 2 courses, `[[1,0]]` true · `[[1,0],[0,1]]` false

> [!tip]- Hint
> Can you finish means: is there no cycle? Start with courses that need nothing, and remove them one by one (Kahn's algorithm).

> [!success]- Target complexity
> Time O(V + E), space O(V + E).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/CourseSchedule.java` · run: `java CourseSchedule.java` from that folder (or F5 in Zed)


### LC 102 · Binary Tree Level Order Traversal · 🟡 Medium
[Link](https://leetcode.com/problems/binary-tree-level-order-traversal/) · Confidence: –  
Pattern: Trees BFS
*My pick to complete the pattern*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[3,9,20,null,null,15,7]` gives `[[3],[9,20],[15,7]]` · empty tree gives `[]`

> [!tip]- Hint
> Use a queue. Save its size before each level, so you know where the level ends.

> [!success]- Target complexity
> Time O(n), space O(n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/BinaryTreeLevelOrderTraversal.java` · run: `java BinaryTreeLevelOrderTraversal.java` from that folder (or F5 in Zed)


### LC 3 · Longest Substring Without Repeating Characters · 🟡 Medium
[Link](https://leetcode.com/problems/longest-substring-without-repeating-characters/) · Confidence: –  
Pattern: Sliding window
*My pick to complete the pattern*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `"abcabcbb"` = 3 · `"bbbbb"` = 1 · `""` = 0 · `"abba"` = 2

> [!tip]- Hint
> Grow the window to the right. On a repeat, move the left side forward, but **never backwards**.

> [!success]- Target complexity
> Time O(n). Space O(size of the character set).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/LongestSubstringWithoutRepeatingCharacters.java` · run: `java LongestSubstringWithoutRepeatingCharacters.java` from that folder (or F5 in Zed)


### LC 729 · My Calendar I · 🟡 Medium
[Link](https://leetcode.com/problems/my-calendar-i/) · Confidence: –  
Pattern: Intervals
*My pick to complete the pattern*

The code version of the booking app design question.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** book 10-20 true · then 15-25 false · then 20-30 true

> [!tip]- Hint
> Two bookings overlap when each one starts before the other ends. A `TreeMap` lets you check only the neighbours.

> [!success]- Target complexity
> List: O(n) per booking. TreeMap: O(log n).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/MyCalendarI.java` · run: `java MyCalendarI.java` from that folder (or F5 in Zed)


### LC 704 · Binary Search · 🟢 Easy
[Link](https://leetcode.com/problems/binary-search/) · Confidence: –  
Pattern: Binary search
*My pick to complete the pattern*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `[-1,0,3,5,9,12]`, 9 gives 4 · 2 gives -1 · one element

> [!tip]- Hint
> Pick one style, such as `lo <= hi`, and use it every time. Mid is `lo + (hi - lo) / 2`.

> [!success]- Target complexity
> Time O(log n), space O(1).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/BinarySearch.java` · run: `java BinarySearch.java` from that folder (or F5 in Zed)


### LC 3484 · Design Spreadsheet · 🟡 Medium
[Link](https://leetcode.com/problems/design-spreadsheet/) · Confidence: –  
Pattern: Design
*My pick to complete the pattern*

A small version of their own product.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** set A1 to 10, then `"=A1+6"` = 16 · reset A1, then `"=A1+6"` = 6

> [!tip]- Hint
> Keep a map from cell name to value. An empty cell counts as 0. Split the formula at the plus sign.

> [!success]- Target complexity
> Set, get and reset are about O(1).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/DesignSpreadsheet.java` · run: `java DesignSpreadsheet.java` from that folder (or F5 in Zed)


### LC 146 · LRU Cache · 🟡 Medium
[Link](https://leetcode.com/problems/lru-cache/) · Confidence: –  
Pattern: Design
*My pick to complete the pattern*

Stretch goal. Skip it if you're short on time.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** capacity 2: put 1, put 2, get 1, put 3, then get 2 = -1

> [!tip]- Hint
> A HashMap finds the node. A doubly linked list keeps the order. Dummy head and tail nodes remove most edge cases.

> [!success]- Target complexity
> get and put are O(1). Space O(capacity).

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/LruCache.java` · run: `java LruCache.java` from that folder (or F5 in Zed)


---

## Extra · Added later

### LC 387 · First Unique Character in a String · 🟢 Easy
[Link](https://leetcode.com/problems/first-unique-character-in-a-string/) · Confidence: –  
Pattern: Hashing
*Listed in a search summary (2021 report, not checked)*

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** `"leetcode"` gives 0 · `"aabb"` gives -1 · `""` gives -1 · capitals or spaces break `int[26]`, so ask first

> [!tip]- Hint
> You can't know a letter is unique until you've seen the whole string. So go through it twice.

> [!success]- Target complexity
> O(n) time. O(1) space, because there are only 26 letters.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/FirstUniqueCharacter.java` · run: `java FirstUniqueCharacter.java` from that folder (or F5 in Zed)


### LC 2248 · Intersection of Multiple Arrays · 🟢 Easy
[Link](https://leetcode.com/problems/intersection-of-multiple-arrays/) · Confidence: –  
Pattern: Hashing
*Closest match to "words that appear in every book" (2023 report, not checked)*

The reported question used **words in books**, not numbers. After you solve it, say what changes: a word can repeat inside one book.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** nothing in common gives `[]` · only one array · the answer must be sorted

> [!tip]- Hint
> Count how many arrays each number appears in. Which count means "in all of them"?

> [!success]- Target complexity
> O(N + r log r) time, O(N) space. N = all numbers together, r = size of the answer.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/IntersectionOfMultipleArrays.java` · run: `java IntersectionOfMultipleArrays.java` from that folder (or F5 in Zed)


### LC 19 · Remove Nth Node From End of List · 🟡 Medium
[Link](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) · Confidence: –  
Pattern: Linked list
*Listed in a search summary (2022 report, not checked)*

No recursion needed.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** removing the head · only one node · removing the last node

> [!tip]- Hint
> Two pointers with a gap of n between them. When the front one reaches the end, where is the back one? A dummy node before the head makes removing the head easy.

> [!success]- Target complexity
> O(L) time in one pass, O(1) space. L = length of the list.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/RemoveNthNodeFromEnd.java` · run: `java RemoveNthNodeFromEnd.java` from that folder (or F5 in Zed)


### LC 230 · Kth Smallest Element in a BST · 🟡 Medium
[Link](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) · Confidence: –  
Pattern: Trees
*My match for the reported tree and BST questions (not checked)*

Do this on **recursion day**, right after Validate BST.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** only one node · k = 1 · k = number of nodes

> [!tip]- Hint
> In a BST, visiting left, then the node, then right gives the values in sorted order. Stop at the k-th one.

> [!success]- Target complexity
> O(h + k) time if you stop early, O(h) space. h = height of the tree.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/KthSmallestInBst.java` · run: `java KthSmallestInBst.java` from that folder (or F5 in Zed)


### LC 236 · Lowest Common Ancestor of a Binary Tree · 🟡 Medium
[Link](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) · Confidence: –  
Pattern: Trees
*My match for the reported tree questions (not checked)*

**Only if time allows**, after recursion day.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** one node is the ancestor of the other · the answer is the root

> [!tip]- Hint
> Ask the left side and the right side: did you find p or q? What does it mean if both say yes?

> [!success]- Target complexity
> O(n) time, O(h) space. h = height of the tree.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/LowestCommonAncestor.java` · run: `java LowestCommonAncestor.java` from that folder (or F5 in Zed)


### LC 79 · Word Search · 🟡 Medium
[Link](https://leetcode.com/problems/word-search/) · Confidence: –  
Pattern: Backtracking
*Listed in a search summary (2019 report, not checked)*

**Only if time allows.** Do Max Area of Island first, because it uses the same four directions.

- [ ] Solved without help
- [ ] Redone the next day

- **Edge cases:** the same cell cannot be used twice · one cell · word longer than the board

> [!tip]- Hint
> From each cell, try all four directions for the next letter. Mark the cell before going deeper, and unmark it when you come back.

> [!success]- Target complexity
> O(m · n · 3^L) time, O(L) space. m × n = board size, L = word length.

- **Key insight:** 
- **Practice:** `22-Smartsheet-Prep/code/WordSearch.java` · run: `java WordSearch.java` from that folder (or F5 in Zed)


---

## Day 5 · Mock

- [ ] **45 minutes:** two problems you ticked only once, talking out loud
- [ ] **30 minutes, with AI:** generate a Group Anagrams solution, then test it, find its weak spots and explain every line
- [ ] Redo anything you couldn't solve without help

> [!info] AI in the real interview
> One candidate was asked to use AI tools in the coding round. Use them only if the interviewer says you can.

## Sources

- [Bangalore, June 2025: Group Anagrams](https://leetcode.com/discuss/post/6968675/senior-software-engineer-smartsheet-bang-eaut/)
- [Bangalore, posted Nov 2025: Roman to Integer](https://interviewexperiences.in/experience/smartsheet/smartsheet-senior-software-engineer-bangalore-offer)
- [Posted Feb 2026: Combination Sum and its follow-up](https://interviewexperiences.in/experience/smartsheet/smartsheet-senior-software-engineer-interview-experience)
- [Prep site: TechPrep](https://www.techprep.app/blog/smartsheet-interview-process)
