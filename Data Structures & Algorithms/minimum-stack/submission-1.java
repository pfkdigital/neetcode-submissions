class MinStack {

    private Deque<Integer> stack;
    private Deque<Integer> minimum;

    public MinStack() {
        stack = new ArrayDeque<>();
        minimum = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(minimum.isEmpty()) {
            minimum.push(val);
        } else {
            int minVal = Math.min(minimum.peek(), val);
            minimum.push(minVal);
        }
    }
    
    public void pop() {
        stack.pop();
        minimum.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
       return minimum.peek();
    }
}