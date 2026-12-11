import java.util.*;

class MinStack {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> ms = new Stack<>();
    public MinStack() {
    }

    public void push(int value) {
        st.push(value);
        if (ms.isEmpty() || value <= ms.peek()) {
            ms.push(value);
        }
    }

    public void pop() {
        if (st.isEmpty()) return;
        int val = st.pop();
        if (val == ms.peek()) {
            ms.pop();
        }
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return ms.peek();
    }
}