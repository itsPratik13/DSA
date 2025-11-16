import java.util.*;

public class Graphs {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void InitializeGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));
        graph[1].add(new Edge(1, 2, -4));
        graph[2].add(new Edge(2, 3, 2));
        graph[3].add(new Edge(3, 4, 4));
        graph[4].add(new Edge(4, 1, -1));

    }

    public static void printGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            System.out.println("Neighbours of vertex " + i + " and their weights :");
            for (int j = 0; j < graph[i].size(); j++) {
                Edge e = graph[i].get(j);
                System.out.print("(" + e.dest + "," + e.wt + ")");
                if (j != graph[i].size() - 1) {
                    System.out.print(",");
                }
            }
            System.out.println(); // print newline after each vertex's neighbors
        }
    }

    public static void BFS(ArrayList<Edge>[] graph, int V) { // O(V+E)=time complexity goes to immediate neighbours
                                                             // first
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[V];
        q.offer(0);
        while (!q.isEmpty()) {
            int current = q.poll();
            if (visited[current] == false) {
                System.out.print(current + " ");
                visited[current] = true;

                for (int i = 0; i < graph[current].size(); i++) {
                    Edge e = graph[current].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    public static void DisconnectedBFS(ArrayList<Edge>[] graph, int V, boolean[] visited, int start) {
        Queue<Integer> q = new LinkedList<>();
        /* boolean array in main */
        q.offer(start);
        while (!q.isEmpty()) {
            int current = q.poll();
            if (visited[current] == false) {
                System.out.print(current + " ");
                visited[current] = true;
                for (int i = 0; i < graph[current].size(); i++) {
                    Edge e = graph[current].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    public static void DFS(ArrayList<Edge>[] graph, int current, boolean[] visited) {
        System.out.print(current + " ");
        visited[current] = true;
        for (int i = 0; i < graph[current].size(); i++) {
            Edge e = graph[current].get(i);
            if (visited[e.dest] == false) {
                DFS(graph, e.dest, visited);
            }

        }
    }

    public static void AllPaths(ArrayList<Edge>[] graph, boolean[] visited, int current, int target, String path) {
        if (current == target) {
            System.out.println(path);
            return;
        }
        visited[current] = true;
        for (int i = 0; i < graph[current].size(); i++) {
            Edge e = graph[current].get(i);
            if (visited[e.dest] == false) {

                AllPaths(graph, visited, e.dest, target, path + " -> " + e.dest);

            }
        }
        visited[current] = false;
    }

    public static boolean isCyclicDirected(ArrayList<Edge>[] graph, boolean[] visited, int curr, boolean[] rec) {
        visited[curr] = true;
        rec[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (rec[e.dest]) {
                return true;
            } else if (!visited[e.dest]) {
                if (isCyclicDirected(graph, visited, e.dest, rec)) {
                    return true;
                }
            }
        }
        rec[curr] = false;
        return false;

    }

    public static boolean isCyclicUnDirected(ArrayList<Edge>[] graph, boolean visited[], int curr, int parent) {
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if (visited[e.dest] && e.dest != parent) {
                return true;
            } else if (!visited[e.dest]) {
                if (isCyclicUnDirected(graph, visited, e.dest, curr)) {
                    return true;
                }
            }

        }
        return false;
    }

    public static void TopoSortUtil(ArrayList<Edge>[] graph, boolean[] visited, int curr, Stack<Integer> st) {
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!visited[e.dest]) {
                TopoSortUtil(graph, visited, e.dest, st);
            }

        }
        st.push(curr);

    }

    public static void TopoSort(ArrayList<Edge>[] graph, int V) {
        boolean[] visited = new boolean[V];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                TopoSortUtil(graph, visited, i, st);
            }
        }
        while (!st.isEmpty()) {
            System.out.print(st.pop() + "->");
        }
        System.out.print("end");
    }

    public static class Pair implements Comparable<Pair> {
        int node;
        int dist;

        public Pair(int node, int dist) {
            this.node = node;
            this.dist = dist;

        }

        @Override
        public int compareTo(Pair p2) {
            return this.dist - p2.dist;
        }

    }

    public static void Dijsktra(ArrayList<Edge>[] graph, int src, int V) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int dist[] = new int[V];
        for (int i = 0; i < V; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }

        }
        boolean[] visited = new boolean[V];

        pq.add(new Pair(0, 0));

        while (!pq.isEmpty()) {
            Pair currentPair = pq.remove();
            if (!visited[currentPair.node]) {
                visited[currentPair.node] = true;

                for (int i = 0; i < graph[currentPair.node].size(); i++) {
                    Edge e = graph[currentPair.node].get(i);
                    int u = e.src;
                    int v = e.dest;
                    if (dist[u] + e.wt < dist[v]) {
                        dist[v] = dist[u] + e.wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }
        for (int i = 0; i < V; i++) {
            System.out.print(dist[i] + " ");
        }
        System.out.println();

    }

    public static void BellmanFord(ArrayList<Edge> graph[], int src, int V) {
        int dist[] = new int[V];
        for (int i = 0; i < V; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        for (int i = 0; i < graph.length - 1; i++) {
            // edges - O(E)
            for (int j = 0; j < graph.length; j++) {
                for (int k = 0; k < graph[j].size(); k++) {
                    Edge e = graph[j].get(k);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                        dist[v] = dist[u] + wt;
                    }
                }
            }
        }
        // Detecting Negative Weight Cycle
        for (int j = 0; j < graph.length; j++) {
            for (int k = 0; k < graph[j].size(); k++) {
                Edge e = graph[j].get(k);
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;
                if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                    System.out.println("negative weight cycle exists");
                    break;
                }
            }
        }
        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        /*
         * 1 --- 3
         * / | \
         * 0 | 5 -- 6
         * \ | /
         * 2 --- 4
         */

        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        InitializeGraph(graph);
        BellmanFord(graph, 0, V);

    }
}
