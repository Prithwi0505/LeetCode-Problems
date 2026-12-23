class Solution {
    //fixed sliding window with a simple vowel character check approach
    public boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
    public int maxVowels(String s, int k) {
        int left = 0;
        int right = k-1;
        int maxVowel = Integer.MIN_VALUE;
        int winVowel = 0;
        for(int i = left; i <= right; i++){
            if(isVowel(s.charAt(i))) winVowel++;
        }
        maxVowel = winVowel;
        while(right < s.length()-1){
            if(isVowel(s.charAt(left))) winVowel--;
            left++;
            right++;
            if(isVowel(s.charAt(right))) winVowel++;
            if(winVowel > maxVowel){
                maxVowel = winVowel;
            }
        }
        return maxVowel;
    }
}