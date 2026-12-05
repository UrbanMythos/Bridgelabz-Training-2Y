/** Singly linked list: Inventory Management with merge sort. */
public class Inventory {
    static class Node {
        String name; int id, qty; double price; Node next;
        Node(String n, int i, int q, double p) { name = n; id = i; qty = q; price = p; }
        public String toString() { return id + " | " + name + " | qty=" + qty + " | $" + price; }
    }
    Node head; int size;

    void addAtBeginning(String n, int i, int q, double p) { Node x = new Node(n, i, q, p); x.next = head; head = x; size++; }
    void addAtEnd(String n, int i, int q, double p) {
        Node x = new Node(n, i, q, p);
        if (head == null) head = x; else { Node t = head; while (t.next != null) t = t.next; t.next = x; }
        size++;
    }
    boolean addAtPosition(int pos, String n, int i, int q, double p) {
        if (pos < 1 || pos > size + 1) return false;
        if (pos == 1) { addAtBeginning(n, i, q, p); return true; }
        Node t = head; for (int k = 1; k < pos - 1; k++) t = t.next;
        Node x = new Node(n, i, q, p); x.next = t.next; t.next = x; size++; return true;
    }
    boolean remove(int id) {
        if (head == null) return false;
        if (head.id == id) { head = head.next; size--; return true; }
        Node t = head; while (t.next != null && t.next.id != id) t = t.next;
        if (t.next == null) return false;
        t.next = t.next.next; size--; return true;
    }
    boolean updateQty(int id, int q) { Node n = findById(id); if (n == null) return false; n.qty = q; return true; }
    Node findById(int id) { for (Node t = head; t != null; t = t.next) if (t.id == id) return t; return null; }
    Node findByName(String nm) { for (Node t = head; t != null; t = t.next) if (t.name.equalsIgnoreCase(nm)) return t; return null; }
    double totalValue() { double s = 0; for (Node t = head; t != null; t = t.next) s += t.price * t.qty; return s; }
    void display() { for (Node t = head; t != null; t = t.next) System.out.println("  " + t); }

    // ---- merge sort: O(n log n) time, O(log n) stack ----
    /** field: "name" or "price"; asc: true for ascending */
    void sort(String field, boolean asc) { head = mergeSort(head, field, asc); }
    private Node mergeSort(Node h, String f, boolean asc) {
        if (h == null || h.next == null) return h;
        Node slow = h, fast = h.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Node right = slow.next; slow.next = null;
        return merge(mergeSort(h, f, asc), mergeSort(right, f, asc), f, asc);
    }
    private Node merge(Node a, Node b, String f, boolean asc) {
        Node dummy = new Node("", 0, 0, 0), t = dummy;
        while (a != null && b != null) {
            int c = f.equals("name") ? a.name.compareToIgnoreCase(b.name) : Double.compare(a.price, b.price);
            if (!asc) c = -c;
            if (c <= 0) { t.next = a; a = a.next; } else { t.next = b; b = b.next; }
            t = t.next;
        }
        t.next = (a != null) ? a : b;
        return dummy.next;
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addAtEnd("Keyboard", 101, 10, 25.5);
        inv.addAtEnd("Mouse", 102, 25, 12.0);
        inv.addAtBeginning("Monitor", 103, 5, 150.0);
        inv.addAtPosition(2, "Cable", 104, 100, 3.0);
        System.out.println("Inventory:"); inv.display();
        System.out.println("Total value = " + inv.totalValue());
        inv.updateQty(102, 30);
        System.out.println("Find 'mouse' -> " + inv.findByName("mouse"));
        inv.sort("name", true);  System.out.println("By name asc:");   inv.display();
        inv.sort("price", false); System.out.println("By price desc:"); inv.display();
        inv.remove(104);
        System.out.println("After removing 104, total = " + inv.totalValue());
    }
}
