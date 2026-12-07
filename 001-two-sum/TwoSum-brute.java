
//给定一个整数数组 nums 和一个整数目标值 target
// 请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        for(int i = 0; i<n; i++){
            for(int j = i+1;j<n;j++){
                if(nums[i] + nums[j] ==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[0];
    }
}