



// A.
import java.io.*;
import java.util.*;

public class task7A {

static class Edge {
int to;
long w;

Edge(int to, long w) {
    this.to = to;
    this.w = w;
}
    }

static class Node {
    int v;
    long d;
Node(int v, long d) {
        this.v = v;
        this.d = d;
        }
    }
public static void main(String[] args) throws IOException {

BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
PrintWriter out = new PrintWriter(System.out);

StringTokenizer st = new StringTokenizer(br.readLine());

int N = Integer.parseInt(st.nextToken());
int M = Integer.parseInt(st.nextToken());
int S = Integer.parseInt(st.nextToken());
int D = Integer.parseInt(st.nextToken());

ArrayList<Edge>[] graph = new ArrayList[N + 1];

for (int i = 1; i <= N; i++)
    graph[i] = new ArrayList<>();

int[] u = new int[M];
int[] v = new int[M];
long[] w = new long[M];

st = new StringTokenizer(br.readLine());
for (int i = 0; i < M; i++)
    u[i] = Integer.parseInt(st.nextToken());

st = new StringTokenizer(br.readLine());
for (int i = 0; i < M; i++)
    v[i] = Integer.parseInt(st.nextToken());

st = new StringTokenizer(br.readLine());
for (int i = 0; i < M; i++)
    w[i] = Long.parseLong(st.nextToken());

for (int i = 0; i < M; i++)
    graph[u[i]].add(new Edge(v[i], w[i]));

long[] dist = new long[N + 1];
int[] parent = new int[N + 1];

for (int i = 1; i <= N; i++) {
    dist[i] = Long.MAX_VALUE;
    parent[i] = -1;
}

PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
    if (a.d < b.d) return -1;
    else if (a.d > b.d) return 1;
    else return 0;
});

dist[S] = 0;
pq.add(new Node(S, 0));

while (!pq.isEmpty()) {

    Node cur = pq.poll();
    int x = cur.v;

    if (cur.d != dist[x])
        continue;

    for (Edge e : graph[x]) {

        int y = e.to;
        long nd = dist[x] + e.w;

        if (nd < dist[y]) {
            dist[y] = nd;
            parent[y] = x;
            pq.add(new Node(y, nd));
        }
    }
}

if (dist[D] == Long.MAX_VALUE) {
    out.println(-1);
} else {

    out.println(dist[D]);

    ArrayList<Integer> path = new ArrayList<>();
    int x = D;

    while (x != -1) {
        path.add(x);
        x = parent[x];
            }

    Collections.reverse(path);

    for (int i = 0; i < path.size(); i++)
        out.print(path.get(i) + " ");

    out.println();
        }
        out.flush();
    }
}
// B. Where to Meet?
import java.io.*;
import java.util.*;

public class task7B {

    static class Edge {
        int to;
        long w;

        Edge(int to, long w) {
            this.to = to;
            this.w = w;
        }
    }

    static class Node {
        int v;
        long d;

        Node(int v, long d) {
            this.v = v;
            this.d = d;
        }
    }

    // Dijkstra function
    static long[] dijkstra(ArrayList<Edge>[] graph, int start, int N) {

        long[] dist = new long[N + 1];

        for (int i = 1; i <= N; i++) {
            dist[i] = Long.MAX_VALUE;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
            if (a.d < b.d) return -1;
            else if (a.d > b.d) return 1;
            else return 0;
        });

        dist[start] = 0;
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node cur = pq.poll();
            int x = cur.v;

            if (cur.d != dist[x]) {
                continue;
            }

            for (Edge e : graph[x]) {

                int y = e.to;

                long nd = dist[x] + e.w;

                if (nd < dist[y]) {

                    dist[y] = nd;

                    pq.add(new Node(y, nd));
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int A = Integer.parseInt(st.nextToken()); // Alice's start
        int B = Integer.parseInt(st.nextToken()); // Bob's start

        ArrayList<Edge>[] graph = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {

            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());

            graph[u].add(new Edge(v, w)); // directed edge only
        }

        // Run Dijkstra for Alice
        long[] distAlice = dijkstra(graph, A, N);

        // Run Dijkstra for Bob
        long[] distBob = dijkstra(graph, B, N);

        long ans = Long.MAX_VALUE;
        int meet = -1;

        // Check every possible meeting node
        for (int i = 1; i <= N; i++) {

            if (distAlice[i] != Long.MAX_VALUE &&
                distBob[i] != Long.MAX_VALUE) {

                long time = Math.max(distAlice[i], distBob[i]);

                if (time < ans) {
                    ans = time;
                    meet = i;
                }
            }
        }

        if (meet == -1) {
            pw.println(-1);
        } else {
            pw.println(ans + " " + meet);
        }

        pw.flush();
    }
}



//C. Minimize the Danger

import java.io.*;
import java.util.*;

public class task7C {

    static class Edge {
        int to;
        long w;

        Edge(int to, long w) {
            this.to = to;
            this.w = w;
        }
    }

    static class Node {
        int v;
        long d;

        Node(int v, long d) {
            this.v = v;
            this.d = d;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // number of nodes
        int M = Integer.parseInt(st.nextToken()); // number of edges

        ArrayList<Edge>[] graph = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>(); // create list for every node
        }

        for (int i = 0; i < M; i++) {

            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());

            graph[u].add(new Edge(v, w)); // u to v
            graph[v].add(new Edge(u, w)); // v to u (undirected)
        }

        long[] dist = new long[N + 1];

        for (int i = 1; i <= N; i++) {
            dist[i] = Long.MAX_VALUE; // initially infinity
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
            if (a.d < b.d) return -1;
            else if (a.d > b.d) return 1;
            else return 0;
        }); // smallest danger comes first

        dist[1] = 0; // starting node
        pq.add(new Node(1, 0));

        while (!pq.isEmpty()) {

            Node cur = pq.poll(); // take smallest danger
            int x = cur.v;

            if (cur.d != dist[x]) {
                continue; // skip old value
            }

            for (Edge e : graph[x]) {

                int y = e.to; // next node

                long nd = Math.max(dist[x], e.w); // maximum danger

                if (nd < dist[y]) {

                    dist[y] = nd; // update danger

                    pq.add(new Node(y, nd));
                }
            }
        }

        for (int i = 1; i <= N; i++) {

            if (dist[i] == Long.MAX_VALUE) {
                pw.print(-1); // unreachable
            } else {
                pw.print(dist[i]);
            }

            if (i < N) {
                pw.print(" ");
            }
        }

        pw.println();
        pw.flush();
    }
}

// D. Beautiful Path – Minimum Node Weight Path

import java.io.*;
import java.util.*;

public class task7D {

    static class Edge {
        int to;

        Edge(int to) {
            this.to = to;
        }
    }

    static class Node {
        int v;
        long d;

        Node(int v, long d) {
            this.v = v;
            this.d = d;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        long[] weight = new long[N + 1];

        st = new StringTokenizer(br.readLine());

        for (int i = 1; i <= N; i++) {
            weight[i] = Long.parseLong(st.nextToken());
        }

        ArrayList<Edge>[] graph = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++)
            graph[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {

            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph[u].add(new Edge(v));
        }

        long[] dist = new long[N + 1];

        for (int i = 1; i <= N; i++) {
            dist[i] = Long.MAX_VALUE;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
            if (a.d < b.d) return -1;
            else if (a.d > b.d) return 1;
            else return 0;
        });

        dist[S] = weight[S];
        pq.add(new Node(S, weight[S]));

        while (!pq.isEmpty()) {

            Node cur = pq.poll();
            int x = cur.v;

            if (cur.d != dist[x])
                continue;

            for (Edge e : graph[x]) {

                int y = e.to;

                long nd = dist[x] + weight[y];

                if (nd < dist[y]) {

                    dist[y] = nd;

                    pq.add(new Node(y, nd));
                }
            }
        }

        if (dist[D] == Long.MAX_VALUE)
            out.println(-1);
        else
            out.println(dist[D]);

        out.flush();
    }
}



//E. Parity Edges
import java.io.*;
import java.util.*;

public class task7E {

    static class Edge {
        int to;
        long w;

        Edge(int to, long w) {
            this.to = to;
            this.w = w;
        }
    }

    static class Node {
        int v;
        long d;
        int p;

        Node(int v, long d, int p) {
            this.v = v;
            this.d = d;
            this.p = p;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Edge>[] graph = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++)
            graph[i] = new ArrayList<>();

        int[] u = new int[M];
        int[] v = new int[M];
        long[] w = new long[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++)
            u[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++)
            v[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++)
            w[i] = Long.parseLong(st.nextToken());

        for (int i = 0; i < M; i++)
            graph[u[i]].add(new Edge(v[i], w[i]));

        long[][] dist = new long[N + 1][3];

        for (int i = 1; i <= N; i++) {
            for (int j = 0; j < 3; j++) {
                dist[i][j] = Long.MAX_VALUE;
            }
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
            if (a.d < b.d) return -1;
            else if (a.d > b.d) return 1;
            else return 0;
        });

        dist[1][2] = 0;
        pq.add(new Node(1, 0, 2));

        while (!pq.isEmpty()) {

            Node cur = pq.poll();

            int x = cur.v;
            int p = cur.p;

            if (cur.d != dist[x][p])
                continue;

            for (Edge e : graph[x]) {

                int y = e.to;
                int np = (int)(e.w % 2);

                if (p != 2 && p == np)
                    continue;

                long nd = dist[x][p] + e.w;

                if (nd < dist[y][np]) {

                    dist[y][np] = nd;

                    pq.add(new Node(y, nd, np));
                }
            }
        }

        long ans = Math.min(dist[N][0], dist[N][1]);

        if (ans == Long.MAX_VALUE)
            out.println(-1);
        else
            out.println(ans);

        out.flush();
    }
}



// F. Shortest Path Revisited – Second Shortest Path

import java.io.*;
import java.util.*;

public class task7F {

    static class Edge {
        int to;
        long w;

        Edge(int to, long w) {
            this.to = to;
            this.w = w;
        }
    }

    static class Node {
        int v;
        long d;

        Node(int v, long d) {
            this.v = v;
            this.d = d;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        ArrayList<Edge>[] graph = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++)
            graph[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {

            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());

            graph[u].add(new Edge(v, w));
            graph[v].add(new Edge(u, w));
        }

        long[] first = new long[N + 1];
        long[] second = new long[N + 1];

        for (int i = 1; i <= N; i++) {
            first[i] = Long.MAX_VALUE;
            second[i] = Long.MAX_VALUE;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
            if (a.d < b.d) return -1;
            else if (a.d > b.d) return 1;
            else return 0;
        });

        first[S] = 0;
        pq.add(new Node(S, 0));

    while (!pq.isEmpty()) {

        Node cur = pq.poll();
        int x = cur.v;

        if (cur.d > second[x])
            continue;

        for (Edge e : graph[x]) {

            int y = e.to;
            long nd = cur.d + e.w;

            if (nd < first[y]) {

                second[y] = first[y];
                first[y] = nd;

                pq.add(new Node(y, nd));
                }

                else if (nd > first[y] && nd < second[y]) {

                    second[y] = nd;

                    pq.add(new Node(y, nd));
                }
            }
        }

        if (second[D] == Long.MAX_VALUE)
            out.println(-1);
        else
            out.println(second[D]);

        out.flush();
    }
}




//G.Classic Bellman-Ford

import java.io.*;
import java.util.*;

public class task7G {

    static class Edge {
        int u;
        int v;
        long w;

        Edge(int u, int v, long w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {

            StringTokenizer st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            ArrayList<Edge> edges = new ArrayList<>();

            // Read all edges
    for (int i = 0; i < M; i++) {

        st = new StringTokenizer(br.readLine());

        int u = Integer.parseInt(st.nextToken());
        int v = Integer.parseInt(st.nextToken());
        long w = Long.parseLong(st.nextToken());

        edges.add(new Edge(u, v, w));
            }

            // Initialize distances
long[] dist = new long[N + 1];

for (int i = 1; i <= N; i++) {
dist[i] = Long.MAX_VALUE;
}

dist[1] = 0; // starting node

            // Bellman-Ford
for (int i = 1; i < N; i++) {

    boolean changed = false;

    for (Edge e : edges) {

        int u = e.u;
        int v = e.v;
        long w = e.w;

        if (dist[u] != Long.MAX_VALUE) {

            long nd = dist[u] + w;

            if (nd < dist[v]) {

                dist[v] = nd;
                changed = true;
                        }
                    }
                }

                if (!changed) {
                    break;
                }
            }

            // Print shortest distance to node N
            pw.println(dist[N]);
        }

        pw.flush();
    }
}

