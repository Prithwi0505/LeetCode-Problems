class Solution {
    public boolean increasingTriplet(int[] nums) {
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
}