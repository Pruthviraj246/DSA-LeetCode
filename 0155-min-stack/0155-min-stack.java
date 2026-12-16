class MinStack {
    Stack<Pair> st;

    public MinStack() {
        st=new Stack<>();
    }

    public void push(int val) {
        int min=val;
        if(!st.isEmpty()){
            min=Math.min(val,st.peek().minimum);
        }
        st.push(new Pair(val,min));
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek().value;
    }

    public int getMin() {
        return st.peek().minimum;
    }
}

class Pair{
    int value;
    int minimum;

    public Pair(int value,int minimum){
        this.value=value;
        this.minimum=minimum;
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