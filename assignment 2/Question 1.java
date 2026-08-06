//question 1 solution for Java.
//Tree of Trusted Servers.
//we will use arraylist and queue data sturcture for solving this tree question.

import java.util.*;

public class TrustedServers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong();

        int[] key = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            key[i] = sc.nextInt();
        }

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        long[] pathXor = new long[n + 1];
        boolean[] visited = new boolean[n + 1];

        
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        visited[1] = true;
        pathXor[1] = key[1];

        int trustedCount = 0;
        if (pathXor[1] >= k) trustedCount++;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    pathXor[neighbor] = pathXor[node] ^ key[neighbor];
                    if (pathXor[neighbor] >= k) trustedCount++;
                    queue.add(neighbor);
                }
            }
        }

        System.out.println(trustedCount);
    }
}
