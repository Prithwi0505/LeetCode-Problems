class Solution {
    public boolean increasingTriplet1(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : nums) {
            if (num <= first) {
                first = num;        // new smallest
            } else if (num <= second) {
                second = num;       // better middle element
            } else {
                return true;        // first < second < num
            }
        }
        return false;
    }
    public boolean increasingTriplet(int[] nums){
        // practicing/understaning the problem
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] <= first) first = nums[i];
            else if(nums[i] <= second) second = nums[i];
            else return true; // we find first < second < third
        }
        return false;
    }
}