import java.util.*;

/** Stacks & Queues sample problems 1-5, each with a demo in main. */
public class StacksAndQueues {

    // 1. Queue using two stacks: enqueue O(1), dequeue amortised O(1)
    static class QueueUsingStacks {
        private final Deque<Integer> in = new ArrayDeque<>(), out = new ArrayDeque<>();
        void enqueue(int x) { in.push(x); }
        int dequeue() {
            if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());   // transfer only when needed
            if (out.isEmpty()) throw new RuntimeException("Queue underflow");
            return out.pop();
        }
        boolean isEmpty() { return in.isEmpty() && out.isEmpty(); }
    }

    // 2. Sort a stack using recursion
    static void sortStack(Deque<Integer> s) {
        if (s.isEmpty()) return;
        int top = s.pop();
        sortStack(s);
        insertSorted(s, top);
    }
    private static void insertSorted(Deque<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) { s.push(x); return; }   // top ends up as the largest
        int t = s.pop();
        insertSorted(s, x);
        s.push(t);
    }

    // 3. Stock span: monotonic stack of indices with decreasing prices
    static int[] stockSpan(int[] p) {
        int[] span = new int[p.length]; Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < p.length; i++) {
            while (!st.isEmpty() && p[st.peek()] <= p[i]) st.pop();
            span[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        return span;
    }

    // 4. Sliding window maximum: deque of indices with decreasing values
    static int[] slidingMax(int[] a, int k) {
        int[] res = new int[a.length - k + 1]; Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < a.length; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();          // out of window
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast();       // useless elements
            dq.addLast(i);
            if (i >= k - 1) res[i - k + 1] = a[dq.peekFirst()];
        }
        return res;
    }

    // 5. Circular tour: queue simulation, drop the front pump when surplus goes negative
    static int circularTour(int[] petrol, int[] dist) {
        int n = petrol.length; Deque<Integer> q = new ArrayDeque<>();
        int surplus = 0, visited = 0, next = 0;
        while (visited < 2 * n) {                                // at most two passes are ever needed
            while (surplus < 0 && q.size() > 1) { int f = q.pollFirst(); surplus -= petrol[f] - dist[f]; }
            if (surplus < 0 && q.size() == 1) { q.pollFirst(); surplus = 0; }
            q.addLast(next); surplus += petrol[next] - dist[next];
            next = (next + 1) % n; visited++;
            if (q.size() == n && surplus >= 0) return q.peekFirst();
        }
        return -1;
    }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println("1. Queue via stacks: " + q.dequeue() + ", " + q.dequeue());
        q.enqueue(4); System.out.println("   then " + q.dequeue() + ", " + q.dequeue());

        Deque<Integer> s = new ArrayDeque<>(List.of(3, 1, 4, 1, 5, 9, 2, 6));   // 3 is top
        sortStack(s);
        System.out.println("2. Sorted stack (top first): " + s);

        System.out.println("3. Stock span: " + Arrays.toString(stockSpan(new int[]{100, 80, 60, 70, 60, 75, 85})));
        System.out.println("4. Sliding max k=3: " + Arrays.toString(slidingMax(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
        System.out.println("5. Circular tour start: " + circularTour(new int[]{4, 6, 7, 4}, new int[]{6, 5, 3, 5}));
    }
}
