class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
            // Assign a unique group to every item having group = -1
    for (int i = 0; i < n; i++) {
        if (group[i] == -1) {
            group[i] = m++;
        }
    }

    // Create adjacency lists for groups and items
    List<Integer>[] groupGraph = new ArrayList[m];
    List<Integer>[] itemGraph = new ArrayList[n];

    for (int i = 0; i < m; i++) {
        groupGraph[i] = new ArrayList<>();
    }

    for (int i = 0; i < n; i++) {
        itemGraph[i] = new ArrayList<>();
    }

    // Indegree arrays
    int[] groupIndegree = new int[m];
    int[] itemIndegree = new int[n];

    // Build graphs
    for (int i = 0; i < n; i++) {

        for (int prev : beforeItems.get(i)) {

            // Add dependency between items
            itemGraph[prev].add(i);
            itemIndegree[i]++;

            // If items belong to different groups,
            // add dependency between their groups
            if (group[prev] != group[i]) {
                groupGraph[group[prev]].add(group[i]);
                groupIndegree[group[i]]++;
            }
        }
    }

    // Topologically sort groups
    List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

    if (groupOrder.size() != m) {
        return new int[0];
    }

    // Topologically sort items
    List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);

    if (itemOrder.size() != n) {
        return new int[0];
    }

    // Store items according to their groups
    List<Integer>[] groupItems = new ArrayList[m];

    for (int i = 0; i < m; i++) {
        groupItems[i] = new ArrayList<>();
    }

    for (int item : itemOrder) {
        groupItems[group[item]].add(item);
    }

    // Build final answer according to group order
    int[] result = new int[n];
    int index = 0;

    for (int g : groupOrder) {
        for (int item : groupItems[g]) {
            result[index++] = item;
        }
    }

    return result;
}

// Kahn's Algorithm for Topological Sorting
private List<Integer> topoSort(
    List<Integer>[] graph, int[] indegree, int size) {

    Queue<Integer> queue = new LinkedList<>();

    // Add nodes having indegree 0
    for (int i = 0; i < size; i++) {
        if (indegree[i] == 0) {
            queue.offer(i);
        }
    }

    List<Integer> order = new ArrayList<>();

    while (!queue.isEmpty()) {

        int node = queue.poll();
        order.add(node);

        // Visit neighbouring nodes
        for (int neighbor : graph[node]) {

            indegree[neighbor]--;

            if (indegree[neighbor] == 0) {
                queue.offer(neighbor);
            }
        }
    }

    return order;

    }
}