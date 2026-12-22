class Solution {
    public int pivotIndex1(int[] nums) {
        int sum = 0;
        for (int n : nums){
            sum += n;
        }
        int n = nums.length;
        int left = 0;

        for (int i = 0; i < n; i++){
            sum -= nums[i];
            if (sum == left)
                return i;
            left += nums[i];
        }
        return -1;
    }
    public int pivotIndex(int[] nums){
        int sum = 0;
        for(int i : nums){
            sum += i;
        }
        int left = 0;
        for(int i = 0; i < nums.length; i++){
            sum -= nums[i];
            if(left == sum) return i;
            left += nums[i];
        }
        return -1;
    }
}