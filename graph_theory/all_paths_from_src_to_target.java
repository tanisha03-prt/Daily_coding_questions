package graph_theory;

import java.util.ArrayList;
import java.util.List;

public class all_paths_from_src_to_target {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        currentPath.add(0);
        dfs(graph, 0, currentPath, result);
        return result;
    }
    private void dfs(int[][] graph, int node, List<Integer> currentPath, List<List<Integer>> result) {
        int target = graph.length - 1;
        if (node == target) {
            result.add(new ArrayList<>(currentPath)); // Current path ki ek copy result mein daal do
            return;
        }
        for (int nextNode : graph[node]) {
            currentPath.add(nextNode); // Path mein node jodo
            dfs(graph, nextNode, currentPath, result); // Aage explore karo
            currentPath.remove(currentPath.size() - 1); // Backtrack: wapas aate waqt node hatao
        }
    }
}
