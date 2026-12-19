class MinStack {
    Deque<Integer> st; // normal stack 
    Deque<Integer> minst; // minimum stack (minimum element so far)

    public MinStack() {
        st = new ArrayDeque();
        minst = new ArrayDeque();
    }
    
    public void push(int value) {
        st.push(value);
        
        if(minst.isEmpty()){minst.push(value);}

        else{ minst.push(Math.min(minst.peek(), value));}
    }
    
    public void pop() {
        st.pop(); minst.pop();
    }
    
    public int top() {
       return  st.peek();
    }
    
    public int getMin() {
        return minst.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */