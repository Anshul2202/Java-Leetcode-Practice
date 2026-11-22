// 896 - Monotonic Array

class Solution896 {
    public boolean isMonotonic(int[] nums) {
        
        for(int i = 1; i < nums.length; i++){

            if(nums[0] <= nums[nums.length - 1]
                    && !(nums[i] >= nums[i - 1]) ) return false;

            if(nums[0] >= nums[nums.length - 1]
                    && !(nums[i] <= nums[i - 1])) return false;
        }
        
        return true;
    }
}