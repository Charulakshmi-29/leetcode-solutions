// 78. Subsets
// Difficulty: Medium
// Topics: Array, Backtracking, Bit Manipulation
// Problem: https://leetcode.com/problems/subsets/

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        //store all subsets
        List<List<Integer>> result=new ArrayList<>();
        //start recursion with empty subset
        backtrack(0,nums, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int index,int[] nums, List<Integer> current,List<List<Integer>> result){
        //Store the current subset
        result.add(new ArrayList<>(current));
        //Explore available elements
        for(int i=index;i<nums.length;i++){
            //choose the element
            current.add(nums[i]);
            //explore further possibility
            backtrack(i+1,nums,current,result);
            //undo the choice
            current.remove(current.size()-1);
        }
    }
}
