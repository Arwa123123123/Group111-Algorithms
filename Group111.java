import java.util.*;

public class Group111 {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("===== Group 11 Algorithms =====");
            System.out.println("1. Master Theorem");
            System.out.println("2. Selection Problem (k-th smallest)");
            System.out.println("3. Majority Element");
            System.out.println("4. Kruskal's MST Algorithm");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int ch = in.nextInt();

            switch (ch) {
                case 1:
                     System.out.println(solveMaster());
                    break;
                case 2:
                    runSelection();
                    break;
                case 3:
                    runMajority();
                    break;
                case 4:
                    runKruskal();
                    break;
                case 5:
                    System.out.println("Exiting... Bye ");
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }

            System.out.println();
        }
    }

    // =========================================================
// 1) Master Theorem
// =========================================================
public static String solveMaster() {

    System.out.println("=== Master Theorem Analysis ===");
    System.out.println("We analyze recurrences of the form:");
    System.out.println("   T(n) = a · T(n / b) + n^k (log n)^p");
    System.out.println("Please enter your parameters:");
    System.out.println("----------------------------------");

    System.out.print("Enter a (number of subproblems): ");
    double a = in.nextDouble();

    System.out.print("Enter b (subproblem size factor): ");
    double b = in.nextDouble();

    System.out.print("Enter k (exponent of n in f(n)): ");
    double k = in.nextDouble();

    System.out.print("Enter p (exponent of log n in f(n)): ");
    int p = in.nextInt();

    if (p < 0) {
        return "Master Theorem does not apply when p is negative.\n";
    }

    if (a < 1.0 || b <= 1.0) {
        throw new IllegalArgumentException("Master theorem requires a >= 1 and b > 1.");
    }

    double c = Math.log(a) / Math.log(b);
    double eps = 1e-9;

    StringBuilder out = new StringBuilder();
    out.append("\n=== Analysis Result ===\n");
    out.append("Given recurrence:\n")
       .append("T(n) = ").append(a).append(" · T(n/").append(b).append(") + n^").append(k);
    if (p != 0) out.append(" (log n)^").append(p);
    out.append("\n");

    out.append("\nComputed value:\n");
    out.append("log_b(a) = ").append(c).append("\n\n");

    // ───────────────────────────────────────────────
    // CASE 1
    if (k < c - eps) {
        out.append("★ Case 1 selected ★\n");
        out.append("Reason:\n");
        out.append("f(n) grows slower than n^log_b(a), so the recursion term dominates.\n\n");

        out.append("Conclusion:\n");
        out.append("T(n) = Θ(n^").append(c).append(")\n");
    }
    // CASE 2
    else if (Math.abs(k - c) <= eps) {
        out.append("★ Case 2 selected ★\n");
        out.append("Reason:\n");
        out.append("f(n) and n^log_b(a) grow at the same rate.\n\n");

        out.append("Conclusion:\n");
        out.append("T(n) = Θ(n^").append(c).append(" (log n)^").append(p + 1).append(")\n");
    }
    // CASE 3
    else {
        out.append("★ Case 3 selected ★\n");
        out.append("Reason:\n");
        out.append("f(n) grows faster than n^log_b(a), assuming the regularity condition holds.\n\n");

        out.append("Conclusion:\n");
        out.append("T(n) = Θ(n^").append(k);
        if (p != 0) out.append(" (log n)^").append(p);
        out.append(")\n");
    }

    return out.toString();
}


    // =========================================================
    // 2) Selection Problem (k-th smallest)
    // =========================================================
    private static void runSelection() {
        System.out.println("\n=== Selection Problem (k-th smallest) ===");

        System.out.print("Enter number of elements: ");
        int n = in.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        System.out.print("Enter k: ");
        int k = in.nextInt();

        Arrays.sort(arr);

        if (k < 1 || k > n) {
            System.out.println("Invalid k.");
            return;
        }

        System.out.println("k-th smallest = " + arr[k - 1]);
    }

    // =========================================================
    // 3) Majority Element
    // =========================================================
    private static void runMajority() {
        System.out.println("\n=== Majority Element ===");

        System.out.print("Enter number of elements: ");
        int n = in.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        int candidate = 0;
        int count = 0;

        for (int x : arr) {
            if (count == 0) {
                candidate = x;
                count = 1;
            } else if (x == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int freq = 0;
        for (int x : arr) {
            if (x == candidate) freq++;
        }

        if (freq > n / 2) {
            System.out.println("Majority element = " + candidate + " (appears " + freq + " times)");
        } else {
            System.out.println("No majority element found.");
        }
    }

    // =========================================================
    // 4) Kruskal's MST Algorithm
    // =========================================================
    static class Edge implements Comparable<Edge> {
        int u, v, w;
        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
        public int compareTo(Edge other) {
            return this.w - other.w;
        }
    }

    static class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int x, int y) {
            int rx = find(x);
            int ry = find(y);
            if (rx == ry) return false;

            if (rank[rx] < rank[ry]) {
                parent[rx] = ry;
            } else if (rank[ry] < rank[rx]) {
                parent[ry] = rx;
            } else {
                parent[ry] = rx;
                rank[rx]++;
            }
            return true;
        }
    }

    private static void runKruskal() {
        System.out.println("\n=== Kruskal's MST Algorithm ===");

        System.out.print("Enter number of vertices: ");
        int V = in.nextInt();

        System.out.print("Enter number of edges: ");
        int E = in.nextInt();

        Edge[] edges = new Edge[E];

        System.out.println("Enter edges as: u v w (1..V or 0..V-1)");
        for (int i = 0; i < E; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            int w = in.nextInt();

            if (u >= 1 && v >= 1) { // لو دخلتيهم 1..V نحولهم لـ 0..V-1
                u--;
                v--;
            }

            edges[i] = new Edge(u, v, w);
        }

        Arrays.sort(edges);
        DSU dsu = new DSU(V);

        int total = 0;
        List<Edge> mst = new ArrayList<>();

        for (Edge e : edges) {
            if (dsu.union(e.u, e.v)) {
                mst.add(e);
                total += e.w;
                if (mst.size() == V - 1) break;
            }
        }

        System.out.println("\nMST edges:");
        for (Edge e : mst) {
            System.out.println((e.u + 1) + " -- " + (e.v + 1) + " (w=" + e.w + ")");
        }
        System.out.println("Total weight = " + total);
    }
}
