---
tags: [dsa, pattern/arrays-hashing, pattern/arrays-hashing/sliding-window]
status: learning
last_revised: 2026-12-10
---

# Sliding Window

## TL;DR
- **What:** keep a running answer for a contiguous window; when it moves, add the element that comes in and remove the one that goes out, instead of recomputing the whole window.
- **When:** "contiguous subarray / substring" plus a size `k` or a condition (at most, no repeats, sum ≥ target).
- **Complexity:** O(n) time (each element enters and leaves once) · O(1) space, or O(charset) with a count map.

**Rule:** don't recompute the window: add what enters on the right, subtract what leaves on the left.

## Recognition Signals
- "Subarray / substring of size `k`" (max sum, average, count) → fixed-size window
- "Longest / shortest subarray / substring such that …" → variable window: grow `right`, shrink `left` while it's invalid
- "Subarray of size `k` with all distinct values" → fixed window + count map, valid when `count.size() == k`
- "Pick `k` items from the start or the end" → complement: the items left behind are one window of size `n − k`
- ✗ Not this when: the array has negatives and you need sum = k (or ≥ k) → [[04-Prefix-Sum]] + HashMap
- ✗ Not this when: max sum of any length → Kadane, [[01-Linear-Scan]]
- ✗ Not this when: pair from a sorted array (not a contiguous range) → [[02-Two-Pointers]]

## Template
```java
// Fixed size k: build the first window, then slide one step at a time
int windowSum = 0;
for (int i = 0; i < k; i++) windowSum += nums[i];
int best = windowSum;                              // start from a real window, not 0
for (int right = k; right < n; right++) {
    windowSum += nums[right] - nums[right - k];    // in: nums[right] · out: nums[right - k]
    best = Math.max(best, windowSum);
}
```

```java
// Variable size: grow right, shrink left while the window breaks the rule
int left = 0, best = 0;
for (int right = 0; right < n; right++) {
    add(nums[right]);
    while (!valid()) remove(nums[left++]);         // shrink until valid again
    best = Math.max(best, right - left + 1);
}
```

## Variants
| Variant | How it differs | Use when |
|---------|----------------|----------|
| **Fixed size** | window is always `k`, drop `nums[right − k]` each step | "subarray of size k" |
| **Fixed size + count map** | also track counts; drop a key when its count hits 0 | "size k and all distinct / at least m distinct" |
| **Variable size** | `left` moves only while the window is invalid | "longest / shortest such that …" |
| **Complement window** | answer = total − best middle window of size `n − k` | "take k from either end" |

## Problems

### LC 643 · Maximum Average Subarray I · 🟢 Easy
[Link](https://leetcode.com/problems/maximum-average-subarray-i/) · Confidence: ✅

- **Key insight:** max average of size `k` = max sum of size `k` ÷ `k`, so slide a fixed window of sums and divide once at the end.
- **Approach:**
  1. Sum the first `k` elements → `windowSum`, and `maxSum = windowSum`.
  2. For `right` from `k` to `n − 1`: `windowSum += nums[right] − nums[right − k]`, update `maxSum`.
  3. Return `(double) maxSum / k`.
- **Brute → Optimal:** O(n·k) re-sum every window → O(n) slide, add one and drop one.
- **Complexity:** O(n) time · O(1) space
- **Edge cases:** all negative (start `maxSum` from the first window, not 0), `k == n` (one window), `k == 1`, best window at the very end.
- **Clarifying questions:** is `k ≤ n` guaranteed? Can values be negative? How precise must the answer be (double, error ≤ 10⁻⁵)?
- **Follow-ups:** average must be ≥ some value for a length ≥ k (LC 644) → binary search on the answer + prefix sums · return the subarray → remember the `right` that gave `maxSum`, it is `[right − k + 1, right]` · large values → keep the sum in a `long`.
- **Practice:** `01-Arrays/05-Sliding-Window/code/MaximumAverageSubarrayI.java` · run: `java MaximumAverageSubarrayI.java` from that folder (or F5 in Zed)

> [!example]- Code (Java)
> ```java
> public double findMaxAverage(int[] nums, int k) {
>     int windowSum = 0;
>     for (int i = 0; i < k; i++) windowSum += nums[i];   // first window
>     int maxSum = windowSum;                               // not 0: all sums can be negative
>     for (int right = k; right < nums.length; right++) {
>         windowSum += nums[right] - nums[right - k];       // add the new, drop the oldest
>         maxSum = Math.max(maxSum, windowSum);
>     }
>     return (double) maxSum / k;                           // divide once, at the end
> }
> ```

### LC 1423 · Maximum Points You Can Obtain from Cards · 🟡 Medium
[Link](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) · Confidence: ⚠️

- **Key insight:** taking `k` cards from the two ends always leaves one contiguous middle block of `n − k` cards, so maximise what you take = minimise that middle window.
- **Approach:**
  1. Option A (swap ends): take the first `k` cards. Then `k` times: give back the last left card, take the next right card (`score += cardPoints[n − i] − cardPoints[k − i]`), keep the best.
  2. Option B (complement): `total − (min sum of a window of size n − k)`, a plain fixed-size slide.
  3. Both are O(n) or better. A only touches `2k` cards; B is the "complement window" trick that shows up again elsewhere.
- **Brute → Optimal:** O(2ᵏ) try left / right for every pick → O(k) "i from the left, k − i from the right" with a running sum (or prefix sums).
- **Complexity:** O(k) time for A, O(n) for B · O(1) space
- **Edge cases:** `k == n` (take everything; B's window is empty with sum 0), `k == 1`, best cards all on one side, best answer mixes both ends.
- **Clarifying questions:** is `1 ≤ k ≤ n` guaranteed? Are points always positive? Return only the score, or which cards too?
- **Follow-ups:** cards may be negative → both approaches still work (they check every split) · return the chosen cards → remember the best split `i` (left `i`, right `k − i`) · you may take at most `k` (not exactly) → also allow fewer, only matters if negatives exist.
- **Practice:** `01-Arrays/05-Sliding-Window/code/MaximumPointsYouCanObtainFromCards.java` · run: `java MaximumPointsYouCanObtainFromCards.java` from that folder (or F5 in Zed)

> [!example]- Code (Java)
> ```java
> // A: take k from the left, then swap one left card for one right card at a time
> public int maxScore(int[] cardPoints, int k) {
>     int n = cardPoints.length;
>     int score = 0;
>     for (int i = 0; i < k; i++) score += cardPoints[i];  // all k from the left
>     int best = score;
>     for (int i = 1; i <= k; i++) {
>         score += cardPoints[n - i] - cardPoints[k - i];   // give back a left card, take a right card
>         best = Math.max(best, score);
>     }
>     return best;
> }
>
> // B: the cards left behind form one window of size n - k → minimise it
> public int maxScore2(int[] cardPoints, int k) {
>     int n = cardPoints.length, windowSize = n - k;
>     int total = 0;
>     for (int p : cardPoints) total += p;
>     int windowSum = 0;
>     for (int i = 0; i < windowSize; i++) windowSum += cardPoints[i];
>     int minWindow = windowSum;
>     for (int right = windowSize; right < n; right++) {
>         windowSum += cardPoints[right] - cardPoints[right - windowSize];
>         minWindow = Math.min(minWindow, windowSum);
>     }
>     return total - minWindow;                             // k == n → empty window, sum 0
> }
> ```

### LC 2461 · Maximum Sum of Distinct Subarrays With Length K · 🟡 Medium
[Link](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/) · Confidence: ✅

- **Key insight:** a fixed window of size `k` plus a count map: the window is all-distinct exactly when the map has `k` keys, so check `count.size() == k` before you use the sum.
- **Approach:**
  1. Slide `right` over the array: add `nums[right]` to `windowSum` and `count`.
  2. Once `right ≥ k`, drop `out = nums[right − k]`: subtract it from the sum and decrement its count, and **remove the key when it hits 0**.
  3. When the window is full (`right ≥ k − 1`) and `count.size() == k`, update `best` (starts at 0, the answer when no window is valid).
- **Brute → Optimal:** O(n·k) build a set for every window → O(n) slide the sum and the count map together.
- **Complexity:** O(n) time · O(k) space (at most `k` keys in the map)
- **Edge cases:** no valid window → 0, `k == 1` (every window is distinct, answer = max element), `k == n`, a duplicate that just left the window, the same value far apart (fine), sums past `int` (use `long`).
- **Clarifying questions:** what to return when no window is all-distinct (0)? Value range (small → `int[]` counts instead of a map)? Can the sum overflow `int` (n, values up to 10⁵ → yes)?
- **Follow-ups:** at least `m` distinct instead of all `k` (LC 2841) → same window, check `count.size() >= m` · return the subarray → remember the `right` of the best window, it is `[right − k + 1, right]` · longest subarray with all distinct values, any length (LC 3) → variable window, shrink while a duplicate is inside.
- **Practice:** `01-Arrays/05-Sliding-Window/code/MaximumSumOfDistinctSubarraysWithLengthK.java` · run: `java MaximumSumOfDistinctSubarraysWithLengthK.java` from that folder (or F5 in Zed)

> [!example]- Code (Java)
> ```java
> public long maximumSubarraySum(int[] nums, int k) {
>     Map<Integer, Integer> count = new HashMap<>();
>     long windowSum = 0, best = 0;                         // long: sums can pass int; 0 = no valid window
>     for (int right = 0; right < nums.length; right++) {
>         count.merge(nums[right], 1, Integer::sum);
>         windowSum += nums[right];
>         if (right >= k) {                                  // window too big → drop the oldest
>             int out = nums[right - k];
>             windowSum -= out;
>             if (count.merge(out, -1, Integer::sum) == 0) count.remove(out);  // keep size() = distinct count
>         }
>         if (right >= k - 1 && count.size() == k) best = Math.max(best, windowSum);
>     }
>     return best;
> }
> ```

## Pitfalls
- Starting the best value at 0 → wrong when every window sum is negative. Start from the first window.
- Integer division: `maxSum / k` drops the fraction → cast first, `(double) maxSum / k`.
- Off-by-one on what leaves: with `right` as the new element, the one leaving is `nums[right − k]`.
- Count map: forgetting to `remove` a key whose count dropped to 0 → `size()` overcounts the distinct values.
- Sums of up to 10⁵ values of up to 10⁵ overflow `int` → keep the window sum in a `long`.
- "Take from both ends" looks like greedy or DP → it's a complement window; picking the bigger end each time is wrong.

## Related
- [[04-Prefix-Sum]]: range sums with negatives, or "sum = k" counts → prefix + HashMap instead of a window
- [[02-Two-Pointers]]: same two indices, but over pairs in a sorted array, not a contiguous range
- [[01-Linear-Scan]]: Kadane for max sum of any length
