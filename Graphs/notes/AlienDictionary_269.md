# Alien Dictionary — LC 269

## Pattern
Topological Sort — Kahn's Algorithm (BFS)

## Core Idea
Given words sorted according to an unknown alphabet, derive character ordering constraints and construct a directed graph.

### 1. Graph Construction
- Compare every pair of adjacent words.
- Find the first position where their characters differ.
- Create an edge: `ch1 → ch2`.
- Stop comparing that pair after finding the first difference.
- Avoid duplicate edges to prevent incorrect indegree counts.

### 2. Track Characters
- Use `boolean[26] present` to track distinct characters.
- Include characters even if they have no incoming or outgoing edges.

### 3. Indegree + Queue
- Calculate indegree for every character.
- Add present characters with indegree 0 to the queue.
- Process using Kahn's Algorithm:
    1. Remove a character.
    2. Append it to the result.
    3. Decrease indegree of its neighbours.
    4. Add neighbours when indegree becomes 0.

### 4. Invalid Cases

**Prefix violation:**
`["abc", "ab"]` is invalid because a longer word cannot precede its own prefix.

**Cycle:**
If the number of processed characters differs from the number of distinct input characters, return an empty string.

## Important Edge Cases
- Duplicate ordering edges.
- Characters without dependencies.
- Invalid prefix ordering.
- Directed cycles.
- Multiple valid topological orderings.
- A single word containing multiple characters.

## Complexity
Let:
- N = number of words
- L = maximum word length
- V = distinct characters (at most 26)
- E = unique directed edges

Time: `O(N × L + V + E)` with the fixed alphabet size.

Space: `O(V + E)`.

## Key Takeaway
Alien Dictionary is a graph-construction problem followed by Topological Sort. The challenging part is deriving correct dependencies from adjacent words and handling invalid input cases.