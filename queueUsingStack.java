import java.util.*;

class queueUsingStack {
    Stack<Integer> s1;
    Stack<Integer> s2;

    queueUsingStack() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    void enqueue(int x) {
        s1.push(x);
    }

    int dequeue() {
        if (isEmpty()) {
            return -1;
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    int peek() {
        if (isEmpty()) {
            return -1;
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    boolean isEmpty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        queueUsingStack q = new queueUsingStack();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            q.enqueue(sc.nextInt());
        }

        System.out.println(q.dequeue());
        System.out.println(q.peek());
    }
}