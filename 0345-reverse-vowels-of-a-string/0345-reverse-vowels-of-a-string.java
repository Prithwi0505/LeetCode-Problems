class Solution {
    public String reverseVowels1(String s) {
        int left = 0;
        int right = s.length()-1;
        StringBuilder sb = new StringBuilder(s);
        while(left < right){
            while("aeiouAEIOU".indexOf(sb.charAt(left)) == -1){ 
                left++;
                if(left > sb.length()-1) return s;
            }
            while("aeiouAEIOU".indexOf(sb.charAt(right)) == -1){ 
                right--;
                if(right < 0) return s;
            }
            if(left < right){
                char temp = sb.charAt(left);
                sb.setCharAt(left, sb.charAt(right));
                sb.setCharAt(right, temp);
                left++;
                right--;
            }
        }
        String res = sb.toString();
        return res;
    }
    public String reverseVowels(String s){
        int left = 0;
        int right = s.length()-1;
        char[] arr = s.toCharArray();

        while(left < right){
            while(left < right && "aeiouAEIOU".indexOf(arr[left]) == -1){
                left++;
            }
            while(left < right && "aeiouAEIOU".indexOf(arr[right]) == -1){
                right--;
            }
            char tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
        return new String(arr);
    }
}