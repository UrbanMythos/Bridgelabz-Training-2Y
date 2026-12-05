/** Doubly linked list: Undo/Redo for a text editor with bounded history. */
public class UndoRedoEditor {
    static class State { String text; State prev, next; State(String t) { text = t; } }
    private State head, current;       // head = oldest kept state
    private int size; private final int limit;

    UndoRedoEditor(int limit) { this.limit = limit; head = current = new State(""); size = 1; }

    /** New action: discard any redo history, append, trim oldest if over the limit. */
    void type(String newText) {
        current.next = null;                       // drop redo branch (old nodes become garbage)
        // recompute size = states from head to current
        State s = new State(newText); s.prev = current; current.next = s; current = s;
        size = 0; for (State t = head; t != null; t = t.next) size++;
        while (size > limit) { State old = head; head = head.next; head.prev = null; old.next = null; size--; }
    }
    boolean undo() { if (current.prev == null) { System.out.println("Nothing to undo"); return false; } current = current.prev; return true; }
    boolean redo() { if (current.next == null) { System.out.println("Nothing to redo"); return false; } current = current.next; return true; }
    void show() { System.out.println("Current text: \"" + current.text + "\""); }

    public static void main(String[] args) {
        UndoRedoEditor e = new UndoRedoEditor(10);
        e.type("Hello"); e.type("Hello World"); e.type("Hello World!");
        e.show();
        e.undo(); e.show();
        e.undo(); e.show();
        e.redo(); e.show();
        e.type("Hello Java");              // redo history discarded
        e.show(); e.redo();
        // history limit demo
        UndoRedoEditor small = new UndoRedoEditor(3);
        for (String s : new String[]{"a", "ab", "abc", "abcd", "abcde"}) small.type(s);
        small.undo(); small.undo(); small.show();
        System.out.println("Can undo further? " + small.undo());   // only 3 states kept
    }
}
