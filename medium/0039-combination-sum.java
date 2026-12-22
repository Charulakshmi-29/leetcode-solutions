// 39. Combination Sum
// Difficulty: Medium
// Topics: Array, Backtracking
// Problem: https://leetcode.com/problems/combination-sum/

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0,candidates,target, new ArrayList<>(), ans);
        return ans;
    }
    private void backtrack(int index, int[] candidates, int target, List<Integer> ds, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index;i<candidates.length;i++){
            if(candidates[i]>target){
                continue;
            }
            ds.add(candidates[i]);
            backtrack(i,candidates, target-candidates[i],ds,ans);
            ds.remove(ds.size()-1);
        }

    }
}
