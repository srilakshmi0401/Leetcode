// Last updated: 12/24/2026, 2:24:29 PM
1import java.util.Stack;
2class MinStack {
3    private Stack<Integer> st;
4    private Stack<Integer> minSt;
5    public MinStack() {
6        st = new Stack<>();
7        minSt = new Stack<>();
8    }
9    public void push(int val) {
10        st.push(val);
11        if (minSt.isEmpty() || val <= minSt.peek()) {
12            minSt.push(val);
13        }
14    }
15    public void pop() {
16        if (st.isEmpty()) {
17            return;
18        }
19        if (minSt.peek().equals(st.peek())) {
20            minSt.pop();
21        }
22        st.pop();
23    }
24    public int top() {
25        return st.peek();
26    }
27    public int getMin() {
28        return minSt.peek();
29    }
30}
31
32/**
33 * Your MinStack object will be instantiated and called as such:
34 * MinStack obj = new MinStack();
35 * obj.push(value);
36 * obj.pop();
37 * int param_3 = obj.top();
38 * int param_4 = obj.getMin();
39 */