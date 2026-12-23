class Solution {
    public int maxVowels(String s, int k) {
        int left = 0;
        int right = k-1;
        int maxVowel = Integer.MIN_VALUE;
        int winVowel = 0;
        for(int i = left; i <= right; i++){
            if("aeiou".indexOf(s.charAt(i)) >= 0) winVowel++;
        }
        maxVowel = winVowel;
        while(right < s.length()-1){
            if("aeiou".indexOf(s.charAt(left)) >= 0) winVowel--;
            left++;
            right++;
            if("aeiou".indexOf(s.charAt(right)) >= 0) winVowel++;
            if(winVowel > maxVowel){
                maxVowel = winVowel;
            }
        }
        return maxVowel;
    }
}