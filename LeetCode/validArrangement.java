class Solution {

    Map<Integer, List<Integer>> graph;
    List<Integer> traversal;
    Deque<Integer> st;
        
    void dfs(int start) {
        st.push(start);
        while (!st.isEmpty()) {
            int u = st.peek();
            List<Integer> neighbors = graph.get(u);
            if(neighbors != null && !neighbors.isEmpty()) {
                int v = neighbors.remove(neighbors.size() - 1);
                st.push(v);
            } else {
                //System.out.println(u);
                traversal.add(st.pop());
            }
        }
    }

    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        graph = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int u = pairs[i][0], v = pairs[i][1];
            out.merge(u, 1, Integer::sum);
            in.merge(v, 1, Integer::sum);
            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        }
        int start = pairs[0][0];
        for (int key : out.keySet()) {
            if (out.get(key) > in.getOrDefault(key, 0)) {
                start = key;
                break;
            }
        }
        traversal = new ArrayList<>();
        st = new ArrayDeque<>();
        dfs(start);
        Collections.reverse(traversal);
        int[][]result = new int[n][2];
        for (int i = 0; i < traversal.size() - 1; i++) {
            result[i][0] = traversal.get(i);
            result[i][1] = traversal.get(i + 1);
        }
        return result;
    }
}

// out 5 -> 1
// in 1 -> 1 

// out 4 -> 1 
// in 5 -> 1

// out 11 -> 1 
// in 9 -> 1

// out 9 -> 1
// in 4 -> 1
