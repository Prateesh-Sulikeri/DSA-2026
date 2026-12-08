---
tags: [dsa, index, index/pattern, pattern/sliding-window]
status: learning
last_revised: 2026-12-08
---

# 02 · Sliding Window: Index

← [[00-Master-Index|Master Index]]

- **Notes:** [[02-Sliding-Window]]
- **Practice code:** `02-Sliding-Window/code/` · run a file with `java <ProblemName>.java` from that folder (or F5 in Zed)
- **PDFs (local only, not in git):** – (not built yet)

## Which technique?
| Signal in the problem | Jump to |
|-----------------------|---------|
| Max sum / average of a subarray of size `k` | [[02-Sliding-Window#LC 643 · Maximum Average Subarray I · 🟢 Easy\|LC 643 Maximum Average Subarray I]] (fixed window, add the new, drop `nums[right − k]`) |
| Take `k` items from the start or the end, maximise the total | [[02-Sliding-Window#LC 1423 · Maximum Points You Can Obtain from Cards · 🟡 Medium\|LC 1423 Maximum Points from Cards]] (complement: total − min window of size `n − k`) |
| Longest / shortest subarray / substring such that … | [[02-Sliding-Window#Template\|Sliding Window]] (variable: grow right, shrink left while invalid) |

## Problems
| # | Problem | Technique | Diff | Confidence | Practice file |
|---|---------|-----------|------|-----------|---------------|
| 643 | [[02-Sliding-Window#LC 643 · Maximum Average Subarray I · 🟢 Easy\|Maximum Average Subarray I]] | Fixed window, max sum ÷ k | 🟢 | ✅ | `MaximumAverageSubarrayI.java` |
| 1423 | [[02-Sliding-Window#LC 1423 · Maximum Points You Can Obtain from Cards · 🟡 Medium\|Maximum Points from Cards]] | Complement window (n − k) / swap ends | 🟡 | ⚠️ | `MaximumPointsYouCanObtainFromCards.java` |

**Totals:** 2 problems · ✅ 1 · ⚠️ 1 · ❌ 0
