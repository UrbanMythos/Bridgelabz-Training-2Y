/** Doubly linked list: Library Management System. */
public class Library {
    static class Node {
        String title, author, genre; int id; boolean available = true; Node prev, next;
        Node(String t, String a, String g, int i) { title = t; author = a; genre = g; id = i; }
        public String toString() { return id + " | " + title + " | " + author + " | " + genre + " | " + (available ? "Available" : "Issued"); }
    }
    Node head, tail; int count;

    void addAtBeginning(String t, String a, String g, int id) {
        Node n = new Node(t, a, g, id);
        if (head == null) head = tail = n; else { n.next = head; head.prev = n; head = n; }
        count++;
    }
    void addAtEnd(String t, String a, String g, int id) {
        Node n = new Node(t, a, g, id);
        if (tail == null) head = tail = n; else { tail.next = n; n.prev = tail; tail = n; }
        count++;
    }
    boolean addAtPosition(int pos, String t, String a, String g, int id) {
        if (pos < 1 || pos > count + 1) return false;
        if (pos == 1) { addAtBeginning(t, a, g, id); return true; }
        if (pos == count + 1) { addAtEnd(t, a, g, id); return true; }
        Node c = head; for (int i = 1; i < pos; i++) c = c.next;
        Node n = new Node(t, a, g, id);
        n.prev = c.prev; n.next = c; c.prev.next = n; c.prev = n; count++;
        return true;
    }
    boolean removeById(int id) {
        for (Node c = head; c != null; c = c.next) if (c.id == id) {
            if (c.prev != null) c.prev.next = c.next; else head = c.next;
            if (c.next != null) c.next.prev = c.prev; else tail = c.prev;
            c.prev = c.next = null; count--; return true;
        }
        return false;
    }
    void search(String key) {   // matches title OR author (case-insensitive, partial)
        boolean f = false;
        for (Node c = head; c != null; c = c.next)
            if (c.title.toLowerCase().contains(key.toLowerCase()) || c.author.toLowerCase().contains(key.toLowerCase())) { System.out.println("  " + c); f = true; }
        if (!f) System.out.println("  no match");
    }
    boolean updateAvailability(int id, boolean avail) {
        for (Node c = head; c != null; c = c.next) if (c.id == id) { c.available = avail; return true; }
        return false;
    }
    void displayForward() { for (Node c = head; c != null; c = c.next) System.out.println("  " + c); }
    void displayReverse() { for (Node c = tail; c != null; c = c.prev) System.out.println("  " + c); }
    int totalBooks() { return count; }

    public static void main(String[] args) {
        Library l = new Library();
        l.addAtEnd("Clean Code", "Robert Martin", "Programming", 1);
        l.addAtEnd("The Alchemist", "Paulo Coelho", "Fiction", 2);
        l.addAtBeginning("Wings of Fire", "APJ Abdul Kalam", "Biography", 3);
        l.addAtPosition(2, "Algorithms", "CLRS", "CS", 4);
        System.out.println("Forward:"); l.displayForward();
        System.out.println("Reverse:"); l.displayReverse();
        System.out.println("Search 'coelho':"); l.search("coelho");
        l.updateAvailability(2, false);
        System.out.println("Remove id 3: " + l.removeById(3));
        System.out.println("After changes:"); l.displayForward();
        System.out.println("Total books: " + l.totalBooks());
    }
}
