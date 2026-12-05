import java.util.*;

/** Singly linked list of users; each user holds a nested linked list of friend IDs. */
public class FriendConnections {
    static class FriendNode { int id; FriendNode next; FriendNode(int i) { id = i; } }
    static class User {
        int id, age; String name; FriendNode friends; User next;
        User(int i, String n, int a) { id = i; name = n; age = a; }
        boolean hasFriend(int fid) { for (FriendNode f = friends; f != null; f = f.next) if (f.id == fid) return true; return false; }
        void addFriend(int fid) { FriendNode f = new FriendNode(fid); f.next = friends; friends = f; }
        boolean removeFriend(int fid) {
            if (friends == null) return false;
            if (friends.id == fid) { friends = friends.next; return true; }
            FriendNode t = friends; while (t.next != null && t.next.id != fid) t = t.next;
            if (t.next == null) return false; t.next = t.next.next; return true;
        }
        int friendCount() { int c = 0; for (FriendNode f = friends; f != null; f = f.next) c++; return c; }
    }
    User head;

    void addUser(int id, String name, int age) {
        User u = new User(id, name, age);
        if (head == null) head = u; else { User t = head; while (t.next != null) t = t.next; t.next = u; }
    }
    User byId(int id) { for (User u = head; u != null; u = u.next) if (u.id == id) return u; return null; }
    User byName(String n) { for (User u = head; u != null; u = u.next) if (u.name.equalsIgnoreCase(n)) return u; return null; }

    boolean addConnection(int a, int b) {
        User x = byId(a), y = byId(b);
        if (x == null || y == null || a == b || x.hasFriend(b)) return false;
        x.addFriend(b); y.addFriend(a); return true;          // friendship is mutual
    }
    boolean removeConnection(int a, int b) {
        User x = byId(a), y = byId(b);
        if (x == null || y == null) return false;
        boolean r1 = x.removeFriend(b), r2 = y.removeFriend(a);
        return r1 && r2;
    }
    List<Integer> mutualFriends(int a, int b) {
        List<Integer> res = new ArrayList<>();
        User x = byId(a), y = byId(b);
        if (x == null || y == null) return res;
        for (FriendNode f = x.friends; f != null; f = f.next) if (y.hasFriend(f.id)) res.add(f.id);
        return res;
    }
    void displayFriends(int id) {
        User u = byId(id);
        if (u == null) { System.out.println("No such user"); return; }
        StringBuilder sb = new StringBuilder(u.name + "'s friends: ");
        for (FriendNode f = u.friends; f != null; f = f.next) sb.append(byId(f.id).name).append(" ");
        System.out.println(sb);
    }
    void countAll() { for (User u = head; u != null; u = u.next) System.out.println("  " + u.name + " -> " + u.friendCount()); }

    public static void main(String[] args) {
        FriendConnections g = new FriendConnections();
        g.addUser(1, "Aman", 22); g.addUser(2, "Bina", 21); g.addUser(3, "Chirag", 23); g.addUser(4, "Divya", 20);
        g.addConnection(1, 2); g.addConnection(1, 3); g.addConnection(2, 3); g.addConnection(3, 4);
        g.displayFriends(1);
        System.out.println("Mutual friends of 1 and 2: " + g.mutualFriends(1, 2));
        System.out.println("Search by name 'divya' -> id " + g.byName("divya").id);
        System.out.println("Friend counts:"); g.countAll();
        System.out.println("Remove 1-3: " + g.removeConnection(1, 3));
        g.displayFriends(1); g.displayFriends(3);
    }
}
