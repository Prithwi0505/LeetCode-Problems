class Solution {
    public int[] countBits1(int n) {
        List<Integer> lis = new ArrayList<>();
        lis.add(0);
        for(int i = 1; i <= n; i++) {
            lis.add(lis.get(i >> 1) + (i & 1));
        }
        return lis.stream().mapToInt(Integer::intValue).toArray();
    }
    public int[] countBits(int n){
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}