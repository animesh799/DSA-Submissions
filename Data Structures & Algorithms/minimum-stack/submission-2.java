class MinStack {

    private Deque<Integer> stack;
    private Deque<Integer> minStack;
    private int min;

    public MinStack() {

        stack=new ArrayDeque<>();
        minStack=new ArrayDeque<>();
        min=Integer.MAX_VALUE;
        
    }
    
    public void push(int val) {
      stack.push(val);
      min=Math.min(min,val);
      minStack.push(min);
        
    }
    
    public void pop() {
        stack.pop();
        minStack.pop();
        if(minStack.isEmpty()){
            min=Integer.MAX_VALUE;
        }else{
            min=minStack.peek();
        }
        

        
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
