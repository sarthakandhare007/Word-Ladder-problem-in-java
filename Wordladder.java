import java.util.*;

public class WordLadderII {
    private Map<String, List<String>> graph = new HashMap<>();
    private Map<String, Integer> dist = new HashMap<>();
    private List<List<String>> result = new ArrayList<>();

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return result;

        bfs(beginWord, endWord, dict);
        if (!dist.containsKey(endWord)) return result;

        List<String> path = new ArrayList<>();
        path.add(beginWord);
        dfs(beginWord, endWord, path);
        return result;
    }

    private void bfs(String begin, String end, Set<String> dict) {
        Queue<String> queue = new LinkedList<>();
        queue.offer(begin);
        dist.put(begin, 0);

        while (!queue.isEmpty()) {
            String word = queue.poll();
            int steps = dist.get(word);

            for (String next : getNeighbors(word, dict)) {
                graph.computeIfAbsent(word, k -> new ArrayList<>()).add(next);
                if (!dist.containsKey(next)) {
                    dist.put(next, steps + 1);
                    queue.offer(next);
                }
            }
        }
    }

    private void dfs(String word, String end, List<String> path) {
        if (word.equals(end)) {
            result.add(new ArrayList<>(path));
            return;
        }
        if (!graph.containsKey(word)) return;

        for (String next : graph.get(word)) {
            if (dist.get(next) == dist.get(word) + 1) {
                path.add(next);
                dfs(next, end, path);
                path.remove(path.size() - 1);
            }
        }
    }

    private List<String> getNeighbors(String word, Set<String> dict) {
        List<String> neighbors = new ArrayList<>();
        char[] arr = word.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            char old = arr[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == old) continue;
                arr[i] = c;
                String next = new String(arr);
                if (dict.contains(next)) neighbors.add(next);
            }
            arr[i] = old;
        }
        return neighbors;
    }

    // Quick test
    public static void main(String[] args) {
        WordLadderII sol = new WordLadderII();
        List<String> wordList = Arrays.asList("hot","dot","dog","lot","log","cog");
        System.out.println(sol.findLadders("hit", "cog", wordList));
        // Output: [[hit, hot, dot, dog, cog], [hit, hot, lot, log, cog]]
    }
}
