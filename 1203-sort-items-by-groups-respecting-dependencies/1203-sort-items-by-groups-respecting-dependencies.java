import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        List<List<Integer>> groupItems = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupItems.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                int prevGroup = group[prev];
                if (prevGroup == currGroup) {
                    itemGraph.get(prev).add(curr);
                    itemInDegree[curr]++;
                } else {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> allGroups = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            allGroups.add(g);
        }
        List<Integer> sortedGroups = topoSort(allGroups, groupGraph, groupInDegree);
        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> members = groupItems.get(g);
            List<Integer> sortedMembers = topoSort(members, itemGraph, itemInDegree);
            if (sortedMembers.size() != members.size()) {
                return new int[0];
            }
            for (int item : sortedMembers) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Integer> nodes, List<List<Integer>> graph, int[] inDegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int node : nodes) {
            if (inDegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>(nodes.size());
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}