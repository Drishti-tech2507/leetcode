class Solution {
    Map<Integer, Stack> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> degree = new HashMap<>();

    for (int[] p : pairs) {

        graph.computeIfAbsent(p[0], k -> new Stack<>()).push(p[1]);

        degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);

        degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);

    }

    int start = pairs[0][0];

    for (int node : degree.keySet()) {

        if (degree.get(node) == 1) {

            start = node;

            break;

        }

    }

    dfs(start);

    Collections.reverse(result);

    int[][] ans = new int[result.size()][2];

    for (int i = 0; i < result.size(); i++) {

        ans[i] = result.get(i);

    }

    return ans;

}

void dfs(int node) {

    Stack<Integer> st = graph.get(node);

    while (st != null && !st.isEmpty()) {

        int next = st.pop();

        dfs(next);

        result.add(new int[]{node, next});

    }


    }
}