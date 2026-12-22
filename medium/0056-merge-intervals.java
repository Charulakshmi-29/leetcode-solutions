// 56. Merge Intervals
// Difficulty: Medium
// Topics: Array, Sorting, Quicksort
// Problem: https://leetcode.com/problems/merge-intervals/

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        List<int[]> result=new ArrayList<>();
        //Add the first interval
        result.add(intervals[0]);
        //compare and merge intervals
        for(int i=1;i<intervals.length;i++){
            int[] last=result.get(result.size()-1);
            if(intervals[i][0]<=last[1]){
                last[1]=Math.max(last[1],intervals[i][1]);
            }
            else{
                result.add(intervals[i]);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
