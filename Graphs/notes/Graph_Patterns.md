# Graphs: Complete Cheat Sheet (Java)

Sections 1 to 9 are topics already practiced. Section 11 is a preview of topics still to learn.

---

## 0. How to identify the pattern (read this first)

| If the problem says... | Think | Section |
|---|---|---|
| nodes and edges, "build the graph" | adjacency list | 1 |
| "number of groups / provinces / components / islands" | loop all nodes, DFS on each unvisited one, `count++` | 3, 6 |
| "is there a path from A to B", "can we reach" | DFS or BFS from A, early exit | 4 |
| "minimum steps / moves / distance" (unweighted) | **BFS** with levels | 5, 6 |
| grid, 4 directions | cell = node, `dirs` array, 3-test gate | 6 |
| "spreads from many places at once" (rotting oranges, fire) | multi-source BFS | 7 |
| "trapped / surrounded / enclosed / cannot reach the border" | DFS from the border, then count or flip the rest | 8 |
| "nearest X for every cell" | multi-source BFS from all X cells | 7 |
| very deep input (long chain, 100,000 nodes) | iterative DFS or BFS (avoid `StackOverflowError`) | 2 |

**One question to ask yourself when stuck:**
"If I do this for every cell separately, am I repeating the same search?"
If yes, search once from the side where the answer ends up (the border, or all the targets).

**DFS or BFS?**
- Reachability or counting regions: either works.
- Minimum steps in an unweighted graph or grid: BFS only.
- Exploring all paths or undoing choices: DFS (backtracking).

---

## 1. Graph representation

### Adjacency list (the default)
Space O(V + E). Neighbors of a node: O(degree).

```java
List<List<Integer>> g = new ArrayList<>();
for (int i = 0; i < n; i++) g.add(new ArrayList<>());
for (int[] e : edges) {
    g.get(e[0]).add(e[1]);
    g.get(e[1]).add(e[0]);      // remove this line for a directed graph
}
```

### Weighted graph
```java
class Edge {
    int to, weight;
    Edge(int to, int weight) { this.to = to; this.weight = weight; }
}

List<List<Edge>> g = new ArrayList<>();
for (int i = 0; i < n; i++) g.add(new ArrayList<>());
for (int[] e : edges) {                       // e = {u, v, w}
    g.get(e[0]).add(new Edge(e[1], e[2]));
    g.get(e[1]).add(new Edge(e[0], e[2]));    // remove if directed
}
// shortcut: List<List<int[]>> and g.get(u).add(new int[]{v, w});
```

### Adjacency matrix
Space O(V²). Neighbors of a node: O(V). Edge check `matrix[i][j]`: O(1).
Use it only for dense graphs or small V.

```java
int[][] matrix = new int[n][n];
matrix[u][v] = 1;
matrix[v][u] = 1;     // undirected
```

### Facts to remember
- Sum of all degrees = 2E (undirected), so average degree = 2E / V.
- Directed graph: each edge is stored once.
- Adding the reverse edge to a directed graph silently turns it into an undirected one.

---

## 2. DFS

Idea: go as deep as possible, then backtrack to the last junction that still has unexplored paths.

### Recursive
```java
void dfs(int node, List<List<Integer>> g, boolean[] visited) {
    visited[node] = true;
    for (int nei : g.get(node)) {
        if (!visited[nei]) dfs(nei, g, visited);
    }
}
```
- Time O(V + E). Each node is entered once, and each edge is checked twice (undirected).
- Extra space O(V): `visited` plus recursion depth (at most V).
- Depth is not the same as total work. Depth is how many calls wait on the stack at once.

### Iterative (own stack)
```java
void dfsIter(int start, List<List<Integer>> g, boolean[] visited) {
    Deque<Integer> stack = new ArrayDeque<>();
    stack.push(start);
    while (!stack.isEmpty()) {
        int node = stack.pop();
        if (visited[node]) continue;      // mark on pop: duplicates are skipped here
        visited[node] = true;
        for (int nei : g.get(node)) {
            if (!visited[nei]) stack.push(nei);
        }
    }
}
```
- Time O(V + E).
- Mark on pop: stack can hold up to O(E) entries. Mark on push: stack stays O(V).
- Order differs from recursion (last pushed is explored first). Both are valid DFS.

### Why iterative?
A chain of 100,000 nodes makes recursion pile up too many calls, and Java throws `StackOverflowError`. Own stack = no crash.

---

## 3. Connected components

Idea: every unvisited node found by the outer loop is a new component. DFS marks the whole component.

### With adjacency list (LeetCode 323)
```java
int countComponents(int n, int[][] edges) {
    List<List<Integer>> g = new ArrayList<>();
    for (int i = 0; i < n; i++) g.add(new ArrayList<>());
    for (int[] e : edges) {
        g.get(e[0]).add(e[1]);
        g.get(e[1]).add(e[0]);
    }
    boolean[] visited = new boolean[n];
    int count = 0;
    for (int i = 0; i < n; i++) {
        if (!visited[i]) {
            count++;
            dfs(i, g, visited);
        }
    }
    return count;
}
```
Time O(V + E), extra space O(V).

### With adjacency matrix (Number of Provinces, LeetCode 547)
```java
int findCircleNum(int[][] isConnected) {
    int n = isConnected.length;
    boolean[] visited = new boolean[n];
    int count = 0;
    for (int i = 0; i < n; i++) {
        if (!visited[i]) {
            count++;
            dfs(isConnected, i, visited);
        }
    }
    return count;
}

void dfs(int[][] m, int node, boolean[] visited) {
    visited[node] = true;
    for (int nei = 0; nei < m.length; nei++) {
        if (m[node][nei] == 1 && !visited[nei]) dfs(m, nei, visited);
    }
}
```
Time O(V²) because each node scans a full row. Extra space O(V).

---

## 4. Reachability (is there a path from A to B?)

No outer loop. Start only from the source. Return early.

### DFS version (LeetCode 1971)
```java
boolean dfs(int node, int dest, List<List<Integer>> g, boolean[] visited) {
    if (node == dest) return true;
    visited[node] = true;
    for (int nei : g.get(node)) {
        if (!visited[nei]) {
            if (dfs(nei, dest, g, visited)) return true;   // pass true upward
        }
    }
    return false;
}
```

### BFS version
```java
boolean bfs(List<List<Integer>> g, int source, int dest) {
    boolean[] visited = new boolean[g.size()];
    Queue<Integer> q = new ArrayDeque<>();
    q.offer(source);
    visited[source] = true;
    while (!q.isEmpty()) {
        int cur = q.poll();
        if (cur == dest) return true;
        for (int nei : g.get(cur)) {
            if (!visited[nei]) {
                visited[nei] = true;
                q.offer(nei);
            }
        }
    }
    return false;
}
```
Time O(V + E), extra space O(V). If `source == dest`, both return `true` immediately.

---

## 5. BFS (queue)

Idea: a ripple in water. First everything 1 step away, then 2 steps, then 3. The first time BFS reaches a node is by the fewest edges (unweighted graph).

### Plain traversal
```java
void bfs(int start, List<List<Integer>> g) {
    boolean[] visited = new boolean[g.size()];
    Queue<Integer> q = new ArrayDeque<>();
    q.offer(start);
    visited[start] = true;             // mark when ADDING
    while (!q.isEmpty()) {
        int cur = q.poll();
        System.out.println(cur);
        for (int nei : g.get(cur)) {
            if (!visited[nei]) {
                visited[nei] = true;   // mark when ADDING
                q.offer(nei);
            }
        }
    }
}
```

### Shortest distance (number of edges)
```java
int shortestDist(List<List<Integer>> g, int source, int dest) {
    boolean[] visited = new boolean[g.size()];
    Queue<Integer> q = new ArrayDeque<>();
    q.offer(source);
    visited[source] = true;
    int steps = 0;
    while (!q.isEmpty()) {
        int size = q.size();                  // freeze: nodes in this level
        for (int i = 0; i < size; i++) {
            int cur = q.poll();
            if (cur == dest) return steps;
            for (int nei : g.get(cur)) {
                if (!visited[nei]) {
                    visited[nei] = true;
                    q.offer(nei);
                }
            }
        }
        steps++;                              // one level finished
    }
    return -1;                                // never reached
}
```

### Rules
- **Mark visited when adding**, not on poll. Otherwise the same node enters the queue many times.
- Levels are needed only when you need the distance.
- Time O(V + E), extra space O(V).

---

## 6. Grid problems

A grid is a graph. Each cell is a node, and its neighbors are the 4 cells around it.

```java
int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
```

**The 3-test gate (in this order):**
1. Inside the grid: `nr >= 0 && nr < rows && nc >= 0 && nc < cols`
2. Open (or land): `grid[nr][nc] == 0`
3. Not visited: `!visited[nr][nc]`

The bounds check goes first, or `grid[nr][nc]` throws `ArrayIndexOutOfBoundsException`.
`grid.length` is rows and `grid[0].length` is cols.

### Grid BFS: count reachable cells
```java
int reachableCells(int[][] grid) {
    int rows = grid.length, cols = grid[0].length;
    if (grid[0][0] == 1) return 0;                  // start is a wall

    boolean[][] visited = new boolean[rows][cols];
    Queue<int[]> q = new ArrayDeque<>();
    q.offer(new int[]{0, 0});
    visited[0][0] = true;
    int count = 0;
    int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

    while (!q.isEmpty()) {
        int[] cur = q.poll();
        count++;
        int r = cur[0], c = cur[1];
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                    && grid[nr][nc] == 0 && !visited[nr][nc]) {
                visited[nr][nc] = true;
                q.offer(new int[]{nr, nc});
            }
        }
    }
    return count;
}
```

### Grid BFS: shortest path, top-left to bottom-right
```java
int shortestPathGrid(int[][] grid) {
    int rows = grid.length, cols = grid[0].length;
    if (grid[0][0] == 1 || grid[rows-1][cols-1] == 1) return -1;

    boolean[][] visited = new boolean[rows][cols];
    Queue<int[]> q = new ArrayDeque<>();
    q.offer(new int[]{0, 0});
    visited[0][0] = true;
    int steps = 0;
    int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

    while (!q.isEmpty()) {
        int size = q.size();
        for (int i = 0; i < size; i++) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1];
            if (r == rows - 1 && c == cols - 1) return steps;
            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && grid[nr][nc] == 0 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        steps++;
    }
    return -1;
}
```

### Grid DFS: Number of Islands (LeetCode 200)
Sink visited land (`'1'` to `'0'`) so a separate `visited` array is not needed.

```java
int numIslands(char[][] grid) {
    int count = 0;
    for (int r = 0; r < grid.length; r++) {
        for (int c = 0; c < grid[0].length; c++) {
            if (grid[r][c] == '1') {
                count++;
                dfs(grid, r, c);
            }
        }
    }
    return count;
}

void dfs(char[][] grid, int r, int c) {
    if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return;
    if (grid[r][c] != '1') return;
    grid[r][c] = '0';                       // mark BEFORE the recursive calls
    dfs(grid, r + 1, c);
    dfs(grid, r - 1, c);
    dfs(grid, r, c + 1);
    dfs(grid, r, c - 1);
}
```
Time and space O(rows x cols) (space is the recursion depth in the worst case).
If the input must not be changed, use a `visited` array instead.

---

## 7. Multi-source BFS (Rotting Oranges, LeetCode 994)

Idea: ink dropped in several places spreads from all of them at the same time. Put **all** sources in the queue at the start. One level = one unit of time.

```java
int orangesRotting(int[][] grid) {
    int rows = grid.length, cols = grid[0].length;
    Queue<int[]> q = new ArrayDeque<>();
    int fresh = 0;

    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (grid[i][j] == 2) q.offer(new int[]{i, j});
            else if (grid[i][j] == 1) fresh++;
        }
    }

    int steps = 0;
    int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

    while (!q.isEmpty() && fresh > 0) {     // stop as soon as nothing is left to rot
        int size = q.size();
        for (int i = 0; i < size; i++) {
            int[] cur = q.poll();
            for (int[] d : dirs) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && grid[nr][nc] == 1) {
                    grid[nr][nc] = 2;       // acts as "visited"
                    fresh--;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        steps++;
    }
    return fresh == 0 ? steps : -1;
}
```

- `fresh > 0` in the loop condition avoids the **last-level trap** (an extra `steps++` after everything has rotted). It also gives 0 when there are no fresh oranges at the start.
- `fresh--` must happen each time an orange rots.
- `fresh > 0` after the queue empties means some orange is unreachable, so return `-1`.
- Time and space O(rows x cols).
- Same trick for "distance to nearest X": put every X in the queue first.

---

## 8. Boundary traversal ("trapped" problems)

Idea: instead of asking "which cells are trapped?", ask "which cells can escape?". Start from the border, mark everything connected to it, and what remains unmarked is trapped.

### Number of Enclaves (LeetCode 1020)
```java
int numEnclaves(int[][] grid) {
    int m = grid.length, n = grid[0].length;
    boolean[][] visited = new boolean[m][n];

    for (int i = 0; i < m; i++) {
        dfs(grid, i, 0, visited);          // left column
        dfs(grid, i, n - 1, visited);      // right column
    }
    for (int j = 0; j < n; j++) {
        dfs(grid, 0, j, visited);          // top row
        dfs(grid, m - 1, j, visited);      // bottom row
    }

    int count = 0;
    for (int i = 0; i < m; i++)
        for (int j = 0; j < n; j++)
            if (grid[i][j] == 1 && !visited[i][j]) count++;
    return count;
}

void dfs(int[][] grid, int r, int c, boolean[][] visited) {
    if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return;
    if (grid[r][c] == 0 || visited[r][c]) return;
    visited[r][c] = true;
    dfs(grid, r - 1, c, visited);
    dfs(grid, r + 1, c, visited);
    dfs(grid, r, c - 1, visited);
    dfs(grid, r, c + 1, visited);
}
```

### Surrounded Regions (LeetCode 130): modify in place with a marker
```java
void solve(char[][] board) {
    if (board.length == 0 || board[0].length == 0) return;
    int m = board.length, n = board[0].length;

    for (int i = 0; i < m; i++) {
        if (board[i][0] == 'O') dfs(board, i, 0);
        if (board[i][n - 1] == 'O') dfs(board, i, n - 1);
    }
    for (int j = 0; j < n; j++) {
        if (board[0][j] == 'O') dfs(board, 0, j);
        if (board[m - 1][j] == 'O') dfs(board, m - 1, j);
    }

    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (board[i][j] == 'O') board[i][j] = 'X';        // trapped: capture
            else if (board[i][j] == '#') board[i][j] = 'O';   // escaped: restore
        }
    }
}

void dfs(char[][] board, int r, int c) {
    if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) return;
    if (board[r][c] != 'O') return;
    board[r][c] = '#';                      // temporary "safe" marker
    dfs(board, r - 1, c);
    dfs(board, r + 1, c);
    dfs(board, r, c - 1);
    dfs(board, r, c + 1);
}
```

Steps: DFS from border, mark escapees, flip what is left, restore the marks.
Time O(m x n). Same family: Pacific Atlantic Water Flow, 01 Matrix, Walls and Gates.

---

## 9. Complexity table

| Algorithm | Time | Extra space |
|---|---|---|
| Build adjacency list | O(V + E) | O(V + E) |
| DFS / BFS (list) | O(V + E) | O(V) |
| DFS / components (matrix) | O(V²) | O(V) |
| Grid BFS / DFS | O(rows x cols) | O(rows x cols) |
| Multi-source BFS | O(rows x cols) | O(rows x cols) |
| Iterative DFS (mark on pop) | O(V + E) | stack up to O(E) |
| Iterative DFS (mark on push) | O(V + E) | stack up to O(V) |

---

## 10. Common bugs checklist

- Marking visited on poll in BFS (duplicates in the queue).
- `grid[nr][nc]` checked before the bounds check.
- Swapped rows and cols.
- `steps++` inside the inner `for` loop instead of after it.
- Forgetting `-1` when the target is unreachable.
- Not decrementing `fresh` (multi-source BFS).
- Adding the reverse edge in a directed graph.
- `new ArrayList<>()` not created for every node before adding edges.
- Edge cases: empty grid, wall at the start or target, source equals target.
- Writing `visited[edges[i]]` instead of `visited[i]`.
- Java: `List` with a capital L, types on variables, closing every bracket.

---

## 11. Preview: still to learn (not yet practiced)

Only the trigger and the core idea for now. Details come when we study each one.

| Topic | Trigger words | Core idea |
|---|---|---|
| Backtracking | all combinations, permutations, subsets | choose, recurse, **undo after the call returns** |
| Cycle detection | is there a cycle, deadlock | undirected: visited neighbor that is not the parent; directed: node still on the current path |
| Bipartite | two groups, two colors, no conflict | color nodes with 2 colors; a neighbor with the same color means not bipartite |
| Topological sort | ordering with prerequisites, course schedule | process nodes with in-degree 0 first (Kahn's BFS), or DFS finish order |
| Dijkstra | shortest path with weights (non-negative) | priority queue, always expand the smallest distance first |
| Disjoint Set Union | connected groups with merging, are X and Y connected | `find` with path compression, `union` by rank |
| Minimum Spanning Tree | cheapest way to connect everything | Kruskal (sort edges + DSU) or Prim (priority queue) |

---

## Habits for the interview
1. Say the brute force first, then ask: "am I repeating the same search?"
2. Pick DFS or BFS using the table in section 0.
3. State the complexity out loud every time.
4. Test with the edge cases from section 10 before saying "done".