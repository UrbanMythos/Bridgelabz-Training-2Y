/** Doubly linked list: Movie Management System. */
public class MovieManager {
    static class Node {
        String title, director; int year; double rating; Node prev, next;
        Node(String t, String d, int y, double r) { title = t; director = d; year = y; rating = r; }
        public String toString() { return title + " | " + director + " | " + year + " | " + rating; }
    }
    Node head, tail; int size;

    void addAtBeginning(String t, String d, int y, double r) {
        Node n = new Node(t, d, y, r);
        if (head == null) head = tail = n; else { n.next = head; head.prev = n; head = n; }
        size++;
    }
    void addAtEnd(String t, String d, int y, double r) {
        Node n = new Node(t, d, y, r);
        if (tail == null) head = tail = n; else { tail.next = n; n.prev = tail; tail = n; }
        size++;
    }
    boolean addAtPosition(int pos, String t, String d, int y, double r) {
        if (pos < 1 || pos > size + 1) return false;
        if (pos == 1) { addAtBeginning(t, d, y, r); return true; }
        if (pos == size + 1) { addAtEnd(t, d, y, r); return true; }
        Node cur = head; for (int i = 1; i < pos; i++) cur = cur.next;   // node currently at pos
        Node n = new Node(t, d, y, r);
        n.prev = cur.prev; n.next = cur; cur.prev.next = n; cur.prev = n; size++;
        return true;
    }
    boolean removeByTitle(String title) {
        for (Node c = head; c != null; c = c.next) {
            if (c.title.equalsIgnoreCase(title)) {
                if (c.prev != null) c.prev.next = c.next; else head = c.next;
                if (c.next != null) c.next.prev = c.prev; else tail = c.prev;
                c.prev = c.next = null; size--; return true;
            }
        }
        return false;
    }
    void searchByDirector(String d) {
        boolean f = false;
        for (Node c = head; c != null; c = c.next) if (c.director.equalsIgnoreCase(d)) { System.out.println("  " + c); f = true; }
        if (!f) System.out.println("  none found");
    }
    void searchByRating(double r) {
        boolean f = false;
        for (Node c = head; c != null; c = c.next) if (c.rating == r) { System.out.println("  " + c); f = true; }
        if (!f) System.out.println("  none found");
    }
    boolean updateRating(String title, double r) {
        for (Node c = head; c != null; c = c.next) if (c.title.equalsIgnoreCase(title)) { c.rating = r; return true; }
        return false;
    }
    void displayForward() { for (Node c = head; c != null; c = c.next) System.out.println("  " + c); }
    void displayReverse() { for (Node c = tail; c != null; c = c.prev) System.out.println("  " + c); }

    public static void main(String[] a) {
        MovieManager m = new MovieManager();
        m.addAtEnd("Inception", "Nolan", 2010, 8.8);
        m.addAtEnd("Interstellar", "Nolan", 2014, 8.7);
        m.addAtBeginning("Parasite", "Bong", 2019, 8.5);
        m.addAtPosition(2, "3 Idiots", "Hirani", 2009, 8.4);
        System.out.println("Forward:"); m.displayForward();
        System.out.println("Reverse:"); m.displayReverse();
        System.out.println("By director Nolan:"); m.searchByDirector("Nolan");
        System.out.println("By rating 8.4:"); m.searchByRating(8.4);
        m.updateRating("Parasite", 8.6);
        System.out.println("Remove Inception: " + m.removeByTitle("Inception"));
        System.out.println("Forward after changes:"); m.displayForward();
    }
}
