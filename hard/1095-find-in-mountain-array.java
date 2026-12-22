// 1095. Find in Mountain Array
// Difficulty: Hard
// Topics: Array, Binary Search, Interactive, Ternary Search
// Problem: https://leetcode.com/problems/find-in-mountain-array/

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int peak =findpeak(mountainArr);
        int firstTry = binarySearch(mountainArr, target, 0, peak, true);

        if (firstTry != -1) {
            return firstTry;
        }
        return binarySearch(mountainArr, target, peak + 1, mountainArr.length()- 1, false);
    }

    public int findpeak(MountainArray mountainArr){
        int low=0;
        int high=mountainArr.length()-1;
        while(low<high){
            int mid = low +(high-low)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1)){
                low=mid+1;
            }else{
                high = mid;
            }
        }return low;

    }
    public int binarySearch(MountainArray mountainArr,int target, int low, int high ,boolean ascending){
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (mountainArr.get(mid) == target) {
                return mid;
            }
            if(ascending){

                if (mountainArr.get(mid) < target) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }else{

                if (mountainArr.get(mid) > target) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
}
