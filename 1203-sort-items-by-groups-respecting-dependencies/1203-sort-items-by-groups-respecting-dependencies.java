
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        //  Assign unique groups to unassigned items
        int groups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groups++;
            }
        }

        //  Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groups];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < groups; i++)
            groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groups];

        //  Construct dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item-level dependency
                itemGraph[prev].add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {

                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        //  Topological sort of items
        List<Integer> sortedItems =
            topoSort(itemGraph, itemIndegree, n);

        if (sortedItems.size() != n)
            return new int[0];

        //  Topological sort of groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, groups);

        if (sortedGroups.size() != groups)
            return new int[0];

        // Collect sorted items 
        List<Integer>[] itemsInGroup = new ArrayList[groups];

        for (int i = 0; i < groups; i++)
            itemsInGroup[i] = new ArrayList<>();

        for (int item : sortedItems) {
            itemsInGroup[group[item]].add(item);
        }

        //Construct final answer
        int[] ans = new int[n];
        int idx = 0;

        for (int g : sortedGroups) {

            for (int item : itemsInGroup[g]) {
                ans[idx++] = item;
            }
        }

        return ans;
    }

    // Kahn Algorithm
    private List<Integer> topoSort(
        List<Integer>[] graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return result;
    }
}
