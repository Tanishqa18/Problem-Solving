
import java.util.*;

class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, Stack<Integer>> graph = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : out.keySet()) {
            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        int n = pairs.length;
        int[][] ans = new int[n][2];

        for (int i = 0; i < n; i++) {
            ans[i][0] = path.get(n - i);
            ans[i][1] = path.get(n - i - 1);
        }

        return ans;
    }

    private void dfs(int node) {
        Stack<Integer> stack = graph.get(node);

        while (stack != null && !stack.isEmpty()) {
            int next = stack.pop();
            dfs(next);
        }

        path.add(node);
    }
}
