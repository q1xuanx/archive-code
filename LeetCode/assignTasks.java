// LC 1882
class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        // weight, index
        PriorityQueue<int[]> existServer = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });
        // free time, weight, index
        PriorityQueue<int[]> busyServer = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            if (a[1] != b[1]) return a[1] - b[1];
            return a[2] - b[2];
        });

        int n = servers.length;
        for (int i = 0; i < n; i++) {
            existServer.offer(new int[]{servers[i], i});
        }
        int m = tasks.length;
        int time = 0;
        int[] ans = new int[m];
        for (int i = 0; i < m; i++) {
            time = Math.max(time, i);
            while (!busyServer.isEmpty() && busyServer.peek()[0] <= time) {
                int[] server = busyServer.poll();
                existServer.offer(new int[]{server[1], server[2]});
            }
            if (existServer.isEmpty()) {
                time = busyServer.peek()[0];
                while(!busyServer.isEmpty() && busyServer.peek()[0] <= time) {
                    int[] server = busyServer.poll();
                    existServer.offer(new int[]{server[1], server[2]});
                }
            }
            int[] server = existServer.poll();
            ans[i] = server[1];
            busyServer.offer(new int[]{(int)(time + tasks[i]), server[0], server[1]});
        }
        return ans;
    }
}
