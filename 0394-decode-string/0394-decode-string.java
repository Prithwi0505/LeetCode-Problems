class Solution {
    public String decodeString(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            if(st.size() > 0 && s.charAt(i) == ']'){
                StringBuffer curStr = new StringBuffer();
                while(st.peek() != '['){
                    curStr.append(st.pop());
                }
                curStr.reverse();
                st.pop();

                StringBuffer curNum = new StringBuffer();
                while(st.size() > 0 && Character.isDigit(st.peek())){
                    curNum.append(st.pop());
                }
                curNum.reverse();
                int num = Integer.parseInt(curNum.toString());
                
                for(int j = 0; j < num; j++){
                    for(int k = 0; k < curStr.length(); k++){
                        st.push(curStr.charAt(k));
                    }
                }
                continue;
            }
            st.push(s.charAt(i));
        }
        StringBuffer res = new StringBuffer();
        while(st.size() > 0){
            res.append(st.pop());
        }
        res.reverse();
        return res.toString();
    }
}