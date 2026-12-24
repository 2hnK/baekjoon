import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {

    static ArrayList<Edge> edges;
    static int[] parent;
    static int total;
    static int edgeCount;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); // 컴퓨터의 개수

        parent = new int[N];
        for (int i = 0; i < N; i++) {
            parent[i] = i;
        }

        edges = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            String line = br.readLine();

            for (int j = 0; j < N; j++) {
                char c = line.charAt(j);

                int val = 0;
                if (c >= 'a' && c <= 'z') {
                    val = c - 'a' + 1;
                } else if (c >= 'A' && c <= 'Z') {
                    val = c - 'A' + 27;
                }

                total += val;
                
                if (c != '0') {
                    edges.add(new Edge(i, j, val));
                }
            }
        }

        edges.sort((a, b) -> Integer.compare(a.weight, b.weight));

        for (Edge e : edges) {
            if (union(e.from, e.to)) {
                total -= e.weight;
                edgeCount++;
            }
        }

        if (edgeCount == N - 1) {
            System.out.println(total);
        } else {
            System.out.println("-1");
        }
    }

    public static boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY)
            return false;

        parent[rootY] = rootX;
        return true;

    }

    public static int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

}

class Edge {
    int from, to, weight;

    public Edge(int from, int to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }
}