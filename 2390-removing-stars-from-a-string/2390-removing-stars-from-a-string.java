class Solution {
    public String removeStars(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '*'){
                st.pop();
                continue;
            }
            st.push(s.charAt(i));
        }
        StringBuffer res = new StringBuffer();
        while(st.size() > 0){
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}