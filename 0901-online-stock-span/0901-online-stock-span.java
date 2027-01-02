class StockSpanner {
    Deque<int[]> stack;
    public StockSpanner() {
        stack = new ArrayDeque<>();
    }
    
    public int next(int price) {
        int c = 1;
        while(!stack.isEmpty() && price >= stack.peek()[0]){
            c += stack.pop()[1];
        }
        stack.push(new int[]{price, c});
        return c;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */