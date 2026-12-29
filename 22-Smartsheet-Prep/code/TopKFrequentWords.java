// LC 692 · Top K Frequent Words · Medium
// Run: java TopKFrequentWords.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class TopKFrequentWords {
    // ===== SOLUTION =====
    static class Solution {
        public List<String> topKFrequent(String[] words, int k) {
            Map<String, Integer> freqMap = new HashMap<>();

            for (String s : words) {
                freqMap.put(s, freqMap.getOrDefault(s, 0) + 1);
            }

            PriorityQueue<String> minHeap = new PriorityQueue<>(
                (a, b) -> {
                    if (freqMap.get(a).equals(freqMap.get(b))) {
                        return b.compareTo(a);
                    }
                    return Integer.compare(freqMap.get(a), freqMap.get(b));
                }
            );

            for (String s : freqMap.keySet()) {
                minHeap.offer(s);

                if (minHeap.size() > k) {
                    minHeap.poll();
                }
            }

            List<String> res = new ArrayList<>();


            while (!minHeap.isEmpty()) {
                res.add(minHeap.poll());
            }

            Collections.reverse(res);

            return res;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.topKFrequent(new String[]{"i", "love", "leetcode", "i", "love", "coding"}, 2),
                List.of("i", "love"));
        check("tie is alphabetical", s.topKFrequent(new String[]{"b", "a", "c"}, 2),
                List.of("a", "b"));
        check("example 2", s.topKFrequent(new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4),
                List.of("the", "is", "sunny", "day"));
        done();
    }

    // ---- test helpers ----
    static int passed = 0, total = 0;

    static void check(String name, Object actual, Object expected) {
        total++;
        boolean ok = Objects.deepEquals(actual, expected);
        if (ok) passed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + (ok ? "" : "  got " + show(actual) + ", expected " + show(expected)));
    }

    static String show(Object o) {
        String text = Arrays.deepToString(new Object[]{o});
        return text.substring(1, text.length() - 1);
    }

    static void done() {
        System.out.println(passed + "/" + total + " passed");
        if (passed != total) System.exit(1);
    }
}
