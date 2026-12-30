class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque <Integer> st = new ArrayDeque<>();
        for(int i = 0; i < asteroids.length; i++){
            boolean exploded = false;
            while(st.size() >= 1 && asteroids[i] < 0 && st.peek() > 0){
                if(Math.abs(asteroids[i]) > Math.abs(st.peek())){
                    st.pop();
                    continue;
                } 
                else if(Math.abs(asteroids[i]) < Math.abs(st.peek())){
                    exploded = true;
                    break;
                }
                else if(Math.abs(asteroids[i]) == Math.abs(st.peek())){
                    st.pop();
                    exploded = true;
                    break;
                }
            }
            if(!exploded) st.push(asteroids[i]);
        }
        ArrayList<Integer> res = new ArrayList<>();
        while(st.size() > 0){
            res.add(st.pop());
        }
        Collections.reverse(res);
        return res.stream().mapToInt(i -> i).toArray();
    }
}