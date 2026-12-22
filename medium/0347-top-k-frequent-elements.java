// 347. Top K Frequent Elements
// Difficulty: Medium
// Topics: Array, Hash Table, Divide and Conquer, Sorting, Heap (Priority Queue), Bucket Sort, Counting, Quickselect
// Problem: https://leetcode.com/problems/top-k-frequent-elements/

import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Count frequency
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        // Step 2: Create buckets
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }
        // Step 3: Store numbers based on frequency
        for (int num : map.keySet()) {
            int freq = map.get(num);
            buckets.get(freq).add(num);
        }

        // Step 4: Collect top K frequent elements
        int[] result = new int[k];
        int index = 0;

        for (int i = nums.length; i >= 1; i--) {

            for (int num : buckets.get(i)) {
                result[index] = num;
                index++;
                if (index == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
