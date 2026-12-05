# Problem 1 – Directory Size (Recursion mechanics)

## a) Structure
```
function dirSize(node, visiting):
    if node is file:            return node.size            // BASE CASE
    if node is symlink:
        if node.target in visiting: return 0               // BASE CASE (cycle guard)
        return dirSize(node.target, visiting)
    visiting.add(node); total = 0
    for child in node.children: total += dirSize(child, visiting)   // RECURSIVE CASE
    visiting.remove(node)
    return total
```
## b) Trace (call stack, deepest point)
```
dirSize(project)
 dirSize(src)        -> main.java=100, utils.java=50   => src = 150
 dirSize(docs)
   readme.txt = 10
   dirSize(guides) -> setup.pdf = 200               => guides = 200
                                                    => docs = 210
 config.xml = 20
project = 150 + 210 + 20 = 380 KB
```
Max stack depth: project → docs → guides → setup.pdf = 4 frames. Run `DirectorySize.java` to see the full indented trace.

## c) Complexity
Every file/directory is visited exactly once: **O(n)** time where n = files + directories. Space: **O(h)** call stack, h = directory depth (worst case O(n) for a degenerate chain).

## d) Iterative?
Yes – use an explicit **stack** (or queue for BFS) of nodes still to visit (see `sizeIterative`). Same O(n) time; memory lives on the heap so no stack-overflow risk on very deep trees, but the code is slightly longer and less natural than the recursive form.

## e) Symlink cycles
Without protection, `loop -> project/` recurses forever → StackOverflowError. Fix: keep a **visited / in-progress set** (of canonical paths); a second base case returns 0 when the target is already being visited. 
