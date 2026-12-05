/** Singly linked list: Student Record Management. */
public class StudentRecords {
    static class Node {
        int roll; String name; int age; char grade; Node next;
        Node(int r, String n, int a, char g) { roll = r; name = n; age = a; grade = g; }
        public String toString() { return "Roll=" + roll + ", Name=" + name + ", Age=" + age + ", Grade=" + grade; }
    }
    private Node head; private int size;

    void addAtBeginning(int r, String n, int a, char g) {
        Node nd = new Node(r, n, a, g); nd.next = head; head = nd; size++;
    }
    void addAtEnd(int r, String n, int a, char g) {
        Node nd = new Node(r, n, a, g);
        if (head == null) head = nd;
        else { Node t = head; while (t.next != null) t = t.next; t.next = nd; }
        size++;
    }
    /** position is 1-based; position size+1 appends. */
    boolean addAtPosition(int pos, int r, String n, int a, char g) {
        if (pos < 1 || pos > size + 1) { System.out.println("Invalid position " + pos); return false; }
        if (pos == 1) { addAtBeginning(r, n, a, g); return true; }
        Node t = head;
        for (int i = 1; i < pos - 1; i++) t = t.next;
        Node nd = new Node(r, n, a, g); nd.next = t.next; t.next = nd; size++;
        return true;
    }
    boolean deleteByRoll(int roll) {
        if (head == null) { System.out.println("List is empty"); return false; }
        if (head.roll == roll) { Node d = head; head = head.next; d.next = null; size--; return true; }
        Node t = head;
        while (t.next != null && t.next.roll != roll) t = t.next;
        if (t.next == null) return false;
        Node d = t.next; t.next = d.next; d.next = null; size--;
        return true;
    }
    Node search(int roll) { for (Node t = head; t != null; t = t.next) if (t.roll == roll) return t; return null; }
    boolean updateGrade(int roll, char g) { Node n = search(roll); if (n == null) return false; n.grade = g; return true; }
    void display() {
        if (head == null) { System.out.println("(no records)"); return; }
        for (Node t = head; t != null; t = t.next) System.out.println("  " + t);
    }

    public static void main(String[] args) {
        StudentRecords s = new StudentRecords();
        s.addAtEnd(2, "Asha", 20, 'A');
        s.addAtBeginning(1, "Ravi", 19, 'B');
        s.addAtEnd(4, "Meera", 21, 'A');
        s.addAtPosition(3, 3, "Kabir", 20, 'C');
        System.out.println("After inserts:"); s.display();
        System.out.println("Search roll 3 -> " + s.search(3));
        s.updateGrade(3, 'B'); System.out.println("Updated grade of 3 -> " + s.search(3));
        System.out.println("Delete roll 1: " + s.deleteByRoll(1));
        System.out.println("Delete roll 99: " + s.deleteByRoll(99));
        System.out.println("Final list:"); s.display();
    }
}
