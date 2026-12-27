class Solution {
    public int[] countBits(int n) {
        List<Integer> lis = new ArrayList<>();
        lis.add(0);
        for(int i = 1; i <= n; i++) {
            lis.add(lis.get(i >> 1) + (i & 1));
        }
        return lis.stream().mapToInt(Integer::intValue).toArray();
    }
}