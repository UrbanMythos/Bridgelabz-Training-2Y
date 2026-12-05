/** Circular singly linked list: Task Scheduler (keeps only a tail pointer; head = tail.next). */
public class TaskScheduler {
    static class Node {
        int id; String name; int priority; String due; Node next;
        Node(int i, String n, int p, String d) { id = i; name = n; priority = p; due = d; }
        public String toString() { return "#" + id + " " + name + " (P" + priority + ", due " + due + ")"; }
    }
    Node tail, current; int size;

    void addAtBeginning(int i, String n, int p, String d) {
        Node nd = new Node(i, n, p, d);
        if (tail == null) { tail = nd; nd.next = nd; current = nd; }
        else { nd.next = tail.next; tail.next = nd; }
        size++;
    }
    void addAtEnd(int i, String n, int p, String d) {
        addAtBeginning(i, n, p, d);
        if (size > 1) tail = tail.next;      // new node becomes the tail
    }
    boolean addAtPosition(int pos, int i, String n, int p, String d) {
        if (pos < 1 || pos > size + 1) return false;
        if (pos == 1) { addAtBeginning(i, n, p, d); return true; }
        if (pos == size + 1) { addAtEnd(i, n, p, d); return true; }
        Node prev = tail.next; for (int k = 1; k < pos - 1; k++) prev = prev.next;
        Node nd = new Node(i, n, p, d); nd.next = prev.next; prev.next = nd; size++;
        return true;
    }
    boolean removeById(int id) {
        if (tail == null) return false;
        Node prev = tail, cur = tail.next;
        for (int k = 0; k < size; k++, prev = cur, cur = cur.next) {
            if (cur.id == id) {
                if (size == 1) { tail = current = null; }
                else {
                    prev.next = cur.next;
                    if (cur == tail) tail = prev;
                    if (cur == current) current = cur.next;
                }
                cur.next = null; size--; return true;
            }
        }
        return false;
    }
    void viewCurrentAndAdvance() {
        if (current == null) { System.out.println("No tasks"); return; }
        System.out.println("Current: " + current); current = current.next;
    }
    void displayAll() {
        if (tail == null) { System.out.println("  (empty)"); return; }
        Node t = tail.next;
        do { System.out.println("  " + t); t = t.next; } while (t != tail.next);   // stop after one full cycle
    }
    void searchByPriority(int p) {
        if (tail == null) return;
        Node t = tail.next; boolean f = false;
        do { if (t.priority == p) { System.out.println("  " + t); f = true; } t = t.next; } while (t != tail.next);
        if (!f) System.out.println("  none");
    }

    public static void main(String[] args) {
        TaskScheduler s = new TaskScheduler();
        s.addAtEnd(1, "Write report", 2, "10-Dec");
        s.addAtEnd(2, "Code review", 1, "08-Dec");
        s.addAtBeginning(0, "Standup", 3, "06-Dec");
        s.addAtPosition(3, 9, "Deploy", 1, "12-Dec");
        System.out.println("All tasks:"); s.displayAll();
        for (int i = 0; i < 6; i++) s.viewCurrentAndAdvance();     // wraps around
        System.out.println("Priority 1:"); s.searchByPriority(1);
        System.out.println("Remove id 2: " + s.removeById(2));
        System.out.println("Remove id 0 (head): " + s.removeById(0));
        s.displayAll();
    }
}
