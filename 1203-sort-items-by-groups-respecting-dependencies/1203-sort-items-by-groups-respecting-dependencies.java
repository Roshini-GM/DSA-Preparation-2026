import java.util.*;
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree);
        if (sortedGroups.size() != m) {
            return new int[0];
        }
        List<Integer> result = new ArrayList<>();
        for (int g : sortedGroups) {
            Queue<Integer> q = new LinkedList<>();
            for (int i = 0; i < n; i++) {
                if (group[i] == g && itemIndegree[i] == 0) {
                    q.offer(i);
                }
            }
            int count = 0;
            while (!q.isEmpty()) {
                int curr = q.poll();
                result.add(curr);
                count++;
                for (int next : itemGraph.get(curr)) {
                    itemIndegree[next]--;
                    if (itemIndegree[next] == 0) {
                        q.offer(next);
                    }
                }
            }
            int total = 0;
            for (int i = 0; i < n; i++) {
                if (group[i] == g) {
                    total++;
                }
            }
            if (count != total) {
                return new int[0];
            }
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }
        while (!q.isEmpty()) {
            int curr = q.poll();
            result.add(curr);
            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }
        return result;
    }
}
