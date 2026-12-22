// 46. Permutations
// Difficulty: Medium
// Topics: Array, Backtracking
// Problem: https://leetcode.com/problems/permutations/

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(nums,current,result);
        return result;
    }
    public void backtrack(int[] nums, List<Integer> current, List<List<Integer>> result){
        //Base case
        if(current.size() == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        //Try every element
        for(int i=0;i<nums.length;i++){
            //skip already selected elements
            if(current.contains(nums[i])){
                continue;
            }
            //choose
            current.add(nums[i]);
            //explore
            backtrack(nums,current,result);
            //undo the choice
            current.remove(current.size()-1);
        }
    }
}
