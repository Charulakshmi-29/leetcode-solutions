// 215. Kth Largest Element in an Array
// Difficulty: Medium
// Topics: Array, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect
// Problem: https://leetcode.com/problems/kth-largest-element-in-an-array/

class Solution {
    public int findKthLargest(int[] nums, int k) {
        //create a Min Heap
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        //Traverse the array
        for(int num:nums){
            //Insert current element
            pq.add(num);
            //If heap size exceeds k
            if(pq.size()>k){
                //remove teh smallest elemnt
                pq.poll();
            }
        }
        //root contains the Kth largest element
        return pq.peek();
    }
}
