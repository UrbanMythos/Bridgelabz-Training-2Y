/** Circular linked list: Round Robin CPU scheduling (all processes arrive at t=0). */
public class RoundRobin {
    static class Node {
        int pid, burst, remaining, priority, finish; Node next;
        Node(int p, int b, int pr) { pid = p; burst = b; remaining = b; priority = pr; }
    }
    Node tail; int size;

    void addAtEnd(int pid, int burst, int priority) {
        Node n = new Node(pid, burst, priority);
        if (tail == null) { tail = n; n.next = n; } else { n.next = tail.next; tail.next = n; tail = n; }
        size++;
    }
    /** removes process after its execution; keeps `prev` valid for the caller */
    private void remove(Node prev, Node cur) {
        if (size == 1) tail = null;
        else { prev.next = cur.next; if (cur == tail) tail = prev; }
        cur.next = null; size--;
    }
    void display() {
        if (tail == null) { System.out.println("    queue: (empty)"); return; }
        StringBuilder sb = new StringBuilder("    queue: ");
        Node t = tail.next;
        do { sb.append("P").append(t.pid).append("(rem=").append(t.remaining).append(") "); t = t.next; } while (t != tail.next);
        System.out.println(sb);
    }

    void simulate(int quantum) {
        int n = size, time = 0, round = 1;
        Node[] all = new Node[n]; Node x = tail.next;
        for (int i = 0; i < n; i++, x = x.next) all[i] = x;
        Node prev = tail, cur = tail.next;
        while (size > 0) {
            System.out.println("Round " + round++ + ":");
            int inRound = size;
            for (int k = 0; k < inRound; k++) {
                int run = Math.min(quantum, cur.remaining);
                time += run; cur.remaining -= run;
                System.out.println("  P" + cur.pid + " runs " + run + " (t=" + time + ")");
                if (cur.remaining == 0) { cur.finish = time; Node nxt = cur.next; remove(prev, cur); cur = nxt; }
                else { prev = cur; cur = cur.next; }
            }
            display();
        }
        double wt = 0, tat = 0;
        for (Node p : all) { tat += p.finish; wt += p.finish - p.burst; }
        System.out.printf("Average waiting time = %.2f, average turn-around time = %.2f%n", wt / n, tat / n);
    }

    public static void main(String[] args) {
        RoundRobin rr = new RoundRobin();
        rr.addAtEnd(1, 10, 2); rr.addAtEnd(2, 5, 1); rr.addAtEnd(3, 8, 3);
        rr.display();
        rr.simulate(3);
    }
}
