// LC 347 · Top K Frequent Elements · Medium
// Run: java TopKFrequentElements.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class TopKFrequentElements {
    // ===== SOLUTION =====
    static class Solution {
        public int[] topKFrequent(int[] nums, int k) {
            Map<Integer, Integer> freqMap = new HashMap<>();

            for (int n: nums ){
                freqMap.put(n, freqMap.getOrDefault(n, 0) + 1);
            }

            PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> freqMap.get(a) - freqMap.get(b));

            for (int num : freqMap.keySet()) {
                if (minHeap.size() < k) {
                    minHeap.offer(num);
                }

                else if (freqMap.get(num) > freqMap.get(minHeap.peek())) {
                    minHeap.poll();
                    minHeap.offer(num);
                }
            }

            int[] res = new int[k];

            for (int i=0 ; i<k ; i++) {
                res[i] = minHeap.poll();
            }

            return res;
        } // TC: O(n + m log k)
        // SC: O(m) where k <= m'


        public int[] topKFrequent2(int[] nums, int k) {
            Map<Integer, Integer> freqMap = new HashMap<>();
            for (int n : nums) {
                freqMap.put(n, freqMap.getOrDefault(n, 0) + 1);
            }

            List<Integer>[] buckets = new List[nums.length + 1];

            for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
                int num = entry.getKey();
                int freq = entry.getValue();

                if (buckets[freq] == null) {
                    buckets[freq] = new ArrayList<>();
                }

                buckets[freq].add(num);
            }

            int[] res = new int[k];
            int idx = 0;

            for (int freq = buckets.length - 1 ; freq >= 0 && idx < k ; freq--) {
                if (buckets[freq] != null) {
                    for (int num : buckets[freq]) {
                        res[idx++] = num;

                        if (idx == k) {
                            return res;
                        }
                    }
                }
            }

            return res;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", sorted(s.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)),
                new int[]{1, 2});
        check("single value", sorted(s.topKFrequent(new int[]{1}, 1)),
                new int[]{1});
        check("negative numbers", sorted(s.topKFrequent(new int[]{-1, -1, 2}, 1)),
                new int[]{-1});
        check("k equals distinct count", sorted(s.topKFrequent(new int[]{4, 5, 5}, 2)),
                new int[]{4, 5});

        check("example 1", sorted(s.topKFrequent2(new int[]{1, 1, 1, 2, 2, 3}, 2)),
                new int[]{1, 2});
        check("single value", sorted(s.topKFrequent2(new int[]{1}, 1)),
                new int[]{1});
        check("negative numbers", sorted(s.topKFrequent2(new int[]{-1, -1, 2}, 1)),
                new int[]{-1});
        check("k equals distinct count", sorted(s.topKFrequent2(new int[]{4, 5, 5}, 2)),
                new int[]{4, 5});
        done();
    }

    // The answer can come back in any order
    static int[] sorted(int[] a) {
        if (a == null) return null;
        int[] copy = a.clone();
        Arrays.sort(copy);
        return copy;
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
