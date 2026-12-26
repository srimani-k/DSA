# DFS-Based Topological Sort

## 1. Concept

Topological Sort is a linear ordering of vertices in a **Directed Acyclic Graph (DAG)** such that for every directed edge `u → v`, vertex `u` appears before `v`.

- Applicable only to directed acyclic graphs.
- Multiple valid topological orderings may exist.
- We use DFS finishing time to generate the ordering.

## 2. Core Pattern: DFS + Postorder

**Important concept: Finishing Time**

A node is finished only after all its neighbours have been explored.

We push the node into a stack AFTER the neighbour loop.

Example:

```text
A → B → C
```

DFS finishing order:

```text
C → B → A
```

Stack popping order:

```text
A → B → C
```

This gives the topological ordering.

## 3. Three-State DFS

We use an integer state array instead of a simple visited array.

| State | Meaning |
|---|---|
| 0 | Not visited |
| 1 | Currently visiting (recursion path) |
| 2 | Completely processed |

### Cycle detection

- Encounter state `1` → Directed cycle detected.
- Encounter state `0` → Explore neighbour using DFS.
- Encounter state `2` → Already processed; skip.

**Why state 1 detects a cycle:**

If DFS encounters a node that is already in the current recursion path, there is a back edge and therefore a directed cycle.

A node with state 2 is not a cycle because its DFS has already completed.

## 4. Algorithm

1. Create a state array of size V, initially all zero.
2. Create an empty stack.
3. Loop through all vertices from `0` to `V-1`.
4. If a vertex has state 0, start DFS.
5. In DFS:
    - Mark current node as state 1.
    - Explore all neighbours.
    - If neighbour has state 1, return false (cycle).
    - If neighbour has state 0, recursively call DFS.
    - If neighbour has state 2, skip it.
    - After all neighbours finish, mark current node state 2.
    - Push current node into stack.
6. If any DFS detects a cycle, no topological ordering exists.
7. Otherwise, pop the stack to obtain the ordering.

## 5. Java Logic — Important Part

```java
boolean dfs(int node) {

    state[node] = 1;

    for (int neighbor : adj.get(node)) {

        if (state[neighbor] == 1) {
            return false;
        }

        if (state[neighbor] == 0) {
            if (!dfs(neighbor)) {
                return false;
            }
        }
    }

    state[node] = 2;
    stack.push(node);

    return true;
}
```

## 6. Why do we need a loop over all vertices?

```java
for (int i = 0; i < V; i++) {
    if (state[i] == 0) {
        if (!dfs(i)) {
            return new ArrayList<>();
        }
    }
}
```

A graph may contain disconnected components.

Starting DFS from only one vertex may leave other components unexplored.

Therefore, we iterate over all vertices and start DFS whenever state is 0.

## 7. Complexity Analysis

| Operation | Complexity |
|---|---|
| Build adjacency list | O(V + E) |
| DFS traversal | O(V + E) |
| Stack operations | O(V) |
| Total Time | **O(V + E)** |
| Auxiliary Space | **O(V)** excluding graph |
| Total Space including graph | **O(V + E)** |

## 8. Kahn's Algorithm vs DFS Topological Sort

| Feature | Kahn's Algorithm | DFS Topological Sort |
|---|---|---|
| Approach | BFS | DFS |
| Data structure | Queue | Stack |
| Indegree | Required | Not required |
| Cycle detection | Processed count != V | Encounter state 1 |
| Ordering | Zero-indegree processing | Finishing time |

## 9. Common Mistakes

1. Pushing the node before exploring neighbours.
2. Using only a boolean visited array for cycle detection.
3. Forgetting to process disconnected components.
4. Forgetting to pop the stack to generate the ordering.
5. Applying topological sort to an undirected graph.
6. Not propagating the false return when a cycle is detected.

## 10. Pattern to Remember

**DFS → Explore neighbours → Finish node → Push into stack → Pop stack**

Three-state memory trick:

- 0 = Not started
- 1 = In progress
- 2 = Completed

Cycle exists when an edge points to a node currently in progress (state 1).

---

**Next practice:** LeetCode 802 — Find Eventual Safe States.

Focus: Understanding how DFS cycle detection can be used to identify safe nodes.
