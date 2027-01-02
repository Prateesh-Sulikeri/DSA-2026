/*
You are given a list of integer arrays. Inside each array, every number is different.

Return a list of the numbers that appear in every array, sorted from smallest to largest.

Example 1
Input:  [[7, 2, 9, 4], [4, 7, 1], [8, 4, 7, 2]]
Output: [4, 7]
Why:    4 and 7 are the only numbers that are in all three arrays.

Example 2
Input:  [[1, 2, 3], [4, 5, 6]]
Output: []
Why:    No number is in both arrays.

Limits
- There are 1 to 1000 arrays.
- Each array has 1 to 1000 numbers.
- Each number is from 1 to 1000.
*/

import java.util.*;

public class Question {

    public static void main(String[] args) {

        int[][] array = new int[][]{{1, 2, 3}, {2, 3, 4}};
        System.out.println(Solution.commonElems(array));

        int[][] array2 = new int[][]{{1, 2, 3}, {4, 5, 6}};
        System.out.println(Solution.commonElems(array2));
    }
}

class Solution {

    public static List<Integer> commonElems(int[][] array) {
        Set<Integer> intersections = new HashSet<>();

        for (int num : array[0]) {
            intersections.add(num);
        }

        for (int i=1 ; i<array.length ; i++) {
            Set<Integer> current = new HashSet<>();

            for (int num : array[i]) {
                current.add(num);
            }

            intersections.removeIf(num -> !current.contains(num));
        }

        List<Integer> res = new ArrayList<>(intersections);

        Collections.sort(res);

        return res;
    }
}
