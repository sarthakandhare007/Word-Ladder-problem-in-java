Problem

Given two words beginWord and endWord, and a dictionary word list,
return all shortest transformation sequences from beginWord to endWord.

Rules:

Only one letter can be changed at a time.

Each transformed word must exist in the word list.



---

Example

Input:
beginWord = "hit"
endWord   = "cog"
wordList  = ["hot","dot","dog","lot","log","cog"]

Output:
[
  ["hit","hot","dot","dog","cog"],
  ["hit","hot","lot","log","cog"]
]


---

🔹 Intuition

This is harder than Word Ladder I (which just asks for the shortest length).
Here we need all shortest paths.

Approach:

1. BFS to build a graph (level-wise) and record the shortest distance to each word.


2. Backtracking (DFS) from beginWord to endWord, only following valid next words that respect shortest distance.

# Word-Ladder-problem-in-java
