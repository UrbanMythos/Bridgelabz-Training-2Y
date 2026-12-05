import java.util.*;

/** Hash map sample problems 1-5 (problem 4 is a from-scratch hash map). */
public class HashMapProblems {

    // 1. All subarrays with zero sum (prefix sum -> list of end indices)
    static List<int[]> zeroSumSubarrays(int[] a) {
        List<int[]> res = new ArrayList<>();
        Map<Integer, List<Integer>> seen = new HashMap<>();
        seen.computeIfAbsent(0, k -> new ArrayList<>()).add(-1);
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            if (seen.containsKey(sum)) for (int start : seen.get(sum)) res.add(new int[]{start + 1, i});
            seen.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return res;
    }

    // 2. Pair with given sum
    static boolean hasPair(int[] a, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int x : a) { if (seen.contains(target - x)) return true; seen.add(x); }
        return false;
    }

    // 3. Longest consecutive sequence, O(n): only start counting at sequence beginnings
    static int longestConsecutive(int[] a) {
        Set<Integer> set = new HashSet<>(); for (int x : a) set.add(x);
        int best = 0;
        for (int x : set) if (!set.contains(x - 1)) {
            int len = 1; while (set.contains(x + len)) len++;
            best = Math.max(best, len);
        }
        return best;
    }

    // 4. Custom hash map: array of linked lists (separate chaining) with resizing
    static class MyHashMap<K, V> {
        private static class Entry<K, V> { K key; V val; Entry<K, V> next; Entry(K k, V v, Entry<K, V> n) { key = k; val = v; next = n; } }
        private Entry<K, V>[] table; private int size;
        @SuppressWarnings("unchecked") MyHashMap() { table = (Entry<K, V>[]) new Entry[16]; }
        private int idx(Object k, int len) { return (k == null ? 0 : k.hashCode() & 0x7fffffff) % len; }
        V get(K key) {
            for (Entry<K, V> e = table[idx(key, table.length)]; e != null; e = e.next) if (Objects.equals(e.key, key)) return e.val;
            return null;
        }
        void put(K key, V val) {
            int i = idx(key, table.length);
            for (Entry<K, V> e = table[i]; e != null; e = e.next) if (Objects.equals(e.key, key)) { e.val = val; return; }
            table[i] = new Entry<>(key, val, table[i]); size++;
            if (size > table.length * 0.75) resize();
        }
        boolean remove(K key) {
            int i = idx(key, table.length); Entry<K, V> prev = null;
            for (Entry<K, V> e = table[i]; e != null; prev = e, e = e.next) if (Objects.equals(e.key, key)) {
                if (prev == null) table[i] = e.next; else prev.next = e.next;
                size--; return true;
            }
            return false;
        }
        int size() { return size; }
        @SuppressWarnings("unchecked") private void resize() {
            Entry<K, V>[] old = table; table = (Entry<K, V>[]) new Entry[old.length * 2];
            for (Entry<K, V> head : old) for (Entry<K, V> e = head; e != null; e = e.next) {
                int i = idx(e.key, table.length); table[i] = new Entry<>(e.key, e.val, table[i]);
            }
        }
    }

    // 5. Two Sum (indices)
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer j = idx.get(target - a[i]);
            if (j != null) return new int[]{j, i};
            idx.put(a[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.print("1. Zero-sum subarrays of [6,3,-1,-3,4,-2,2,4,6,-12,-7]: ");
        for (int[] r : zeroSumSubarrays(new int[]{6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7})) System.out.print("[" + r[0] + ".." + r[1] + "] ");
        System.out.println();
        System.out.println("2. Pair with sum 10 in [8,7,2,5,3,1]? " + hasPair(new int[]{8, 7, 2, 5, 3, 1}, 10));
        System.out.println("3. Longest consecutive in [100,4,200,1,3,2]: " + longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
        MyHashMap<String, Integer> m = new MyHashMap<>();
        for (int i = 0; i < 100; i++) m.put("key" + i, i);
        m.put("key5", 555); m.remove("key6");
        System.out.println("4. Custom map: get(key5)=" + m.get("key5") + ", get(key6)=" + m.get("key6") + ", size=" + m.size());
        System.out.println("5. Two Sum [2,7,11,15] target 9: " + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
    }
}
