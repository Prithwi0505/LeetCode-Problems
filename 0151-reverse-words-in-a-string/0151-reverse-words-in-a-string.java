class Solution {
    public String reverseWords1(String s) {
        //using pointers and arraylist approach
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
    public String reverseWords2(String s){
        //methods and in-place string array reversal approach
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
    public String reverseWords(String s){
        //StringBuilder approach
        StringBuilder res = new StringBuilder();
        int i = s.length()-1;

        while(i >= 0){
            while(i >= 0 && s.charAt(i) == ' '){
                i--;
            }
            if(i < 0) break;
            int j = i;
            while(i >=0 && s.charAt(i) != ' '){
                i--;
            }
            if(res.length() > 0) res.append(" ");
            res.append(s.substring(i+1,j+1));
        }
        return res.toString();
    }
}