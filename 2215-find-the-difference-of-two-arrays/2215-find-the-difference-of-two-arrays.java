class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<Integer> lis1 = new ArrayList<>();
        for(int i = 0; i < nums1.length; i++){
            int j;
            for(j = 0; j < nums2.length; j++){
                if(nums1[i] == nums2[j]) break;
            }
            if(j >= nums2.length && !lis1.contains(nums1[i])) lis1.add(nums1[i]);
        }

        List<Integer> lis2 = new ArrayList<>();
        for(int i = 0; i < nums2.length; i++){
            int j;
            for(j = 0; j < nums1.length; j++){
                if(nums2[i] == nums1[j]) break;
            }
            if(j >= nums1.length && !lis2.contains(nums2[i])) lis2.add(nums2[i]);
        }

        List<List<Integer>> res = new ArrayList<>();
        res.add(lis1);
        res.add(lis2);
        return res;
    }
}