import java.util.*;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        
        // Step 1: Initialize each index as its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Union connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 3: Group characters by their root parent using a Min-Heap
        Map<Integer, PriorityQueue<Character>> componentChars = new HashMap<>();
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentChars.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(chars[i]);
        }

        // Step 4: Reconstruct the string using the smallest available character for each index's group
        for (int i = 0; i < n; i++) {
            int root = find(i);
            chars[i] = componentChars.get(root).poll();
        }

        return new String(chars);
    }

    // Find with path compression
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union two sets
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}
