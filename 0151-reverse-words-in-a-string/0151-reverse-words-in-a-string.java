class Solution {
    public String reverseWords1(String s) {
        int n = s.length();
        List<String> list = new ArrayList<>();

        int left = 0;
        int right = left+1;

        while(left < n){
            while(left < n && s.charAt(left) == ' '){
                left++;
                right++;
            }
            if(left >= n)
                break;
            while(right < n && s.charAt(right) != ' ')
                right++;
            list.add(s.substring(left, right));
            left = right;
            right = left + 1;
        }
        Collections.reverse(list);
        String res = String.join(" ",list);
        return res;
    }
    public String reverseWords(String s){
        String[] words = s.strip().split("\\s+");
        int left = 0;
        int right = words.length-1;

        while(left < right){
            String temp = words[left];
            words[left] = words[right];
            words[right] = temp;
            left++;
            right--;
        }

        String res = String.join(" ", words);
        return res;
    }
}