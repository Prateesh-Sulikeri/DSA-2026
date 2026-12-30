---
tags: [dsa, pattern/stack, pattern/stack/monotonic]
status: learning
last_revised: 2026-12-30
---

# Stack / Monotonic Stack

## TL;DR
- **What:** a monotonic stack keeps items that are still waiting for an answer, in sorted order. A new item answers everything it beats, and those get popped.
- **When:** for each element, find the next (or previous) element that is bigger or smaller.
- **Complexity:** O(n) time · O(n) space. Each element is pushed once and popped at most once.

**Rule:** the stack holds the elements still waiting. When the new element beats the top, pop it and write its answer.

## Recognition Signals
- "Next greater / warmer / bigger element" → monotonic stack, pop while new > top
- "Next smaller element" → monotonic stack, pop while new < top
- "How many days / steps until …" → same stack, store the index so you can subtract
- ✗ Not this when: max of every window of size `k` → monotonic **deque**, because old items also leave from the other end

## Template
```java
// Next greater element: the stack holds INDICES still waiting for an answer
Deque<Integer> stack = new ArrayDeque<>();
for (int i = 0; i < nums.length; i++) {
    while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) { // the new item beats the top
        int waiting = stack.pop();
        answer[waiting] = i;                                   // or i - waiting, or nums[i]
    }
    stack.push(i);                                             // now i waits for its own answer
}
```

## Variants
| Variant | How it differs | Use when |
|---------|----------------|----------|
| **Next greater** | pop while new > top | next bigger / warmer element |
| **Next smaller** | pop while new < top | next smaller element |
| **Previous greater** | pop while top ≤ new, then the top left over is the answer | nearest bigger element on the left |

## Problems

### LC 739 · Daily Temperatures · 🟡 Medium
[Link](https://leetcode.com/problems/daily-temperatures/) · Confidence: ⚠️

- **Key insight:** the stack holds the days still waiting for a warmer day. Today answers every colder day on top of it.
- **Approach:**
  1. Go through the days, with a stack of (temperature, day).
  2. While today is warmer than the top: pop it, and its answer is `today − that day`.
  3. Push today. It now waits for its own warmer day.
  4. Days left on the stack never get warmer, so they keep the default `0`.
- **Brute → Optimal:** O(n²) scan forward from every day → O(n) monotonic stack.
- **Complexity:** O(n) time · O(n) space
- **Edge cases:** always getting colder (all 0), equal temperatures (not warmer, so don't pop), one day.
- **Clarifying questions:** does an equal temperature count as warmer? What do I return when no warmer day comes? How long can the array be?
- **Follow-ups:** why O(n) with a loop in a loop → each day is pushed once and popped at most once · use less memory → store only the index, and read the temperature with `temperatures[stack.peek()]` · return the warmer temperature itself → write `temperatures[i]` instead of `i − day`.
- **Practice:** `03-Stack/code/DailyTemperatures.java` · run: `java DailyTemperatures.java` from that folder (or F5 in Zed)

> [!example]- Code (Java)
> ```java
> class Solution {
>     public int[] dailyTemperatures(int[] temperatures) {
>         int[] res = new int[temperatures.length];
>         record Pair(int first, int second) {}
>         Deque<Pair> stack = new ArrayDeque<>();
>
>         for (int i=0 ; i<temperatures.length ; i++) {
>             while (!stack.isEmpty() && temperatures[i] > stack.peek().first()) {
>                 Pair top = stack.pop();
>                 res[top.second()] = i - top.second();
>             }
>             stack.push(new Pair(temperatures[i], i));
>         }
>
>         return res;
>     }
> }
> ```

## Pitfalls
- `>=` instead of `>` → an equal temperature gets counted as warmer.
- `if` instead of `while` → only one waiting day gets its answer, but one warm day can answer many.
- `stack.peek()` before `!stack.isEmpty()` → NullPointerException on an empty stack.
- `record` needs Java 16 or newer. On an older version, store only the index.

## Related
- [[02-Two-Pointers]]: LC 42 Trapping Rain Water can also be solved with a monotonic stack.
