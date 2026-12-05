/** Circular singly linked list: Online Ticket Reservation System. */
public class TicketReservation {
    static class Node {
        int ticketId, seat; String customer, movie, time; Node next;
        Node(int id, String c, String m, int s, String t) { ticketId = id; customer = c; movie = m; seat = s; time = t; }
        public String toString() { return "#" + ticketId + " | " + customer + " | " + movie + " | seat " + seat + " | " + time; }
    }
    Node tail; int count;     // tail.next == first ticket

    void add(int id, String c, String m, int s, String t) {
        Node n = new Node(id, c, m, s, t);
        if (tail == null) { tail = n; n.next = n; } else { n.next = tail.next; tail.next = n; tail = n; }
        count++;
    }
    boolean remove(int id) {
        if (tail == null) return false;
        Node prev = tail, cur = tail.next;
        do {
            if (cur.ticketId == id) {
                if (cur == prev) tail = null;               // only node
                else { prev.next = cur.next; if (cur == tail) tail = prev; }
                cur.next = null; count--; return true;
            }
            prev = cur; cur = cur.next;
        } while (prev != tail);
        return false;
    }
    void display() {
        if (tail == null) { System.out.println("  (no tickets)"); return; }
        Node t = tail.next;
        do { System.out.println("  " + t); t = t.next; } while (t != tail.next);
    }
    void search(String key) {
        if (tail == null) return;
        boolean f = false; Node t = tail.next;
        do { if (t.customer.equalsIgnoreCase(key) || t.movie.equalsIgnoreCase(key)) { System.out.println("  " + t); f = true; } t = t.next; } while (t != tail.next);
        if (!f) System.out.println("  none");
    }
    int totalTickets() { return count; }

    public static void main(String[] args) {
        TicketReservation r = new TicketReservation();
        r.add(101, "Neha", "Dune", 12, "18:00");
        r.add(102, "Karan", "Oppenheimer", 7, "19:30");
        r.add(103, "Neha", "Barbie", 3, "21:00");
        System.out.println("Tickets:"); r.display();
        System.out.println("Search 'Neha':"); r.search("Neha");
        System.out.println("Remove 102: " + r.remove(102));
        System.out.println("Remove 101 (head): " + r.remove(101));
        System.out.println("Remove 103 (last): " + r.remove(103));
        r.display();
        System.out.println("Total booked: " + r.totalTickets());
    }
}
