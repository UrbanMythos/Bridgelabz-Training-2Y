import java.util.*;

/** Problem 1: recursive directory size calculator (with symlink-cycle protection). */
public class DirectorySize {

    static class Node {
        String name; int sizeKb; boolean isDir;
        List<Node> children = new ArrayList<>();
        Node link;                       // non-null => symbolic link to another directory
        Node(String n, int s) { name = n; sizeKb = s; }                 // file
        Node(String n) { name = n; isDir = true; }                      // directory
        Node add(Node c) { children.add(c); return this; }
    }

    static int depth = 0;
    static boolean trace = true;

    // a) Recursive solution. Base case: a file returns its own size.
    //    Recursive case: a directory = sum of the sizes of its children.
    static int size(Node n, Set<Node> visiting) {
        String pad = "  ".repeat(depth);
        if (trace) System.out.println(pad + "-> size(" + n.name + ")   [stack depth " + (depth + 1) + "]");
        int result;
        if (n.link != null) {                       // e) symlink handling
            if (visiting.contains(n.link)) {        // base case #2: cycle detected
                if (trace) System.out.println(pad + "   cycle via link '" + n.name + "' -> skipped (0 KB)");
                result = 0;
            } else result = size(n.link, visiting);
        } else if (!n.isDir) {                      // base case #1: file
            result = n.sizeKb;
        } else {                                    // recursive case
            visiting.add(n);
            result = 0;
            depth++;
            for (Node c : n.children) result += size(c, visiting);
            depth--;
            visiting.remove(n);
        }
        if (trace) System.out.println(pad + "<- " + n.name + " returns " + result + " KB");
        return result;
    }

    // d) Iterative version using an explicit stack
    static int sizeIterative(Node root) {
        Deque<Node> stack = new ArrayDeque<>();
        Set<Node> seen = new HashSet<>();
        stack.push(root);
        int total = 0;
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            if (n.link != null) n = n.link;
            if (!seen.add(n)) continue;             // visited-set also kills cycles
            if (n.isDir) for (Node c : n.children) stack.push(c);
            else total += n.sizeKb;
        }
        return total;
    }

    public static void main(String[] args) {
        Node project = new Node("project/")
            .add(new Node("src/").add(new Node("main.java", 100)).add(new Node("utils.java", 50)))
            .add(new Node("docs/").add(new Node("readme.txt", 10))
                .add(new Node("guides/").add(new Node("setup.pdf", 200))))
            .add(new Node("config.xml", 20));

        System.out.println("=== Recursive trace ===");
        int total = size(project, new HashSet<>());
        System.out.println("\nTotal (recursive) = " + total + " KB");
        System.out.println("Total (iterative) = " + sizeIterative(project) + " KB");

        // e) Cycle demo: docs/guides/loop -> project/
        Node guides = project.children.get(1).children.get(1);
        Node loop = new Node("loop(symlink to project/)"); loop.link = project;
        guides.add(loop);
        trace = false;
        System.out.println("\nWith symlink cycle, recursive total = " + size(project, new HashSet<>()) + " KB (no infinite recursion)");
    }
}
