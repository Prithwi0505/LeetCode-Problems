class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0;
        int right = k-1;

        double sum = 0;
        for(int i = left; i <= right; i++){
            sum += (double) nums[i];
        }
        double maxAvg = sum / (double) k;

        while(right < nums.length-1){
            sum -= (double) nums[left];
            left++;
            right++;
            sum += (double) nums[right];
            double curAvg = sum / (double) k;
            if(curAvg > maxAvg){
                maxAvg = curAvg;
            }
        }
        return maxAvg;
    }
}