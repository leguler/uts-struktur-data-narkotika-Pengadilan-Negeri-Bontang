package uts.narkotika.struktur;

public class Graph {
    public static class EdgeNode {
        public final int to;
        public final int weight;
        public EdgeNode next;

        public EdgeNode(int to, int weight, EdgeNode next) {
            this.to = to;
            this.weight = weight;
            this.next = next;
        }
    }

    private final int maxVertices;
    private final String[] labels;
    private final EdgeNode[] adj;
    private int vertexCount;
    private int edgeCount;

    public Graph(int maxVertices) {
        if (maxVertices <= 0) {
            throw new IllegalArgumentException("Jumlah vertex maksimal harus > 0");
        }
        this.maxVertices = maxVertices;
        this.labels = new String[maxVertices];
        this.adj = new EdgeNode[maxVertices];
        this.vertexCount = 0;
        this.edgeCount = 0;
    }

    public int addVertex(String label) {
        int existing = findVertexIndex(label);
        if (existing != -1) {
            return existing;
        }
        if (vertexCount >= maxVertices) {
            throw new IllegalStateException("Kapasitas vertex penuh");
        }
        int idx = vertexCount;
        labels[idx] = label;
        vertexCount++;
        return idx;
    }

    public void addEdge(String fromLabel, String toLabel, int weight) {
        int u = findVertexIndex(fromLabel);
        int v = findVertexIndex(toLabel);
        if (u == -1 || v == -1) {
            throw new IllegalArgumentException("Vertex tidak ditemukan");
        }
        if (u == v || weight < 0) {
            throw new IllegalArgumentException("Edge tidak valid (self-loop / bobot negatif)");
        }
        if (hasEdge(u, v)) {
            return;
        }
        adj[u] = new EdgeNode(v, weight, adj[u]);
        adj[v] = new EdgeNode(u, weight, adj[v]);
        edgeCount++;
    }

    public int findVertexIndex(String label) {
        for (int i = 0; i < vertexCount; i++) {
            if (labels[i].equals(label)) {
                return i;
            }
        }
        return -1;
    }

    public boolean hasEdge(int u, int v) {
        EdgeNode cur = adj[u];
        while (cur != null) {
            if (cur.to == v) {
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    public String[] bfs(String startLabel) {
        int start = findVertexIndex(startLabel);
        if (start == -1) {
            throw new IllegalArgumentException("Start vertex tidak ditemukan: " + startLabel);
        }

        boolean[] visited = new boolean[vertexCount];
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        String[] result = new String[vertexCount];
        int count = 0;

        visited[start] = true;
        queue.enqueue(start);

        while (!queue.isEmpty()) {
            int u = queue.dequeue();
            result[count++] = labels[u];

            EdgeNode cur = adj[u];
            while (cur != null) {
                if (!visited[cur.to]) {
                    visited[cur.to] = true;
                    queue.enqueue(cur.to);
                }
                cur = cur.next;
            }
        }

        return trimArray(result, count);
    }

    public String[] dfs(String startLabel) {
        int start = findVertexIndex(startLabel);
        if (start == -1) {
            throw new IllegalArgumentException("Start vertex tidak ditemukan: " + startLabel);
        }

        boolean[] visited = new boolean[vertexCount];
        String[] result = new String[vertexCount];
        int[] count = {0};

        dfsRecursive(start, visited, result, count);
        return trimArray(result, count[0]);
    }

    private void dfsRecursive(int u, boolean[] visited, String[] result, int[] count) {
        visited[u] = true;
        result[count[0]++] = labels[u];

        EdgeNode cur = adj[u];
        while (cur != null) {
            if (!visited[cur.to]) {
                dfsRecursive(cur.to, visited, result, count);
            }
            cur = cur.next;
        }
    }

    public boolean validateInvariant() {
        int totalDirectedEdges = 0;
        for (int u = 0; u < vertexCount; u++) {
            EdgeNode cur = adj[u];
            while (cur != null) {
                if (cur.to < 0 || cur.to >= vertexCount || cur.to == u || cur.weight < 0) {
                    return false;
                }
                if (!hasEdge(cur.to, u)) {
                    return false;
                }
                totalDirectedEdges++;
                cur = cur.next;
            }
        }
        return totalDirectedEdges == edgeCount * 2;
    }

    private String[] trimArray(String[] src, int length) {
        String[] out = new String[length];
        for (int i = 0; i < length; i++) {
            out[i] = src[i];
        }
        return out;
    }

    public int getVertexCount() {
        return vertexCount;
    }

    public int getEdgeCount() {
        return edgeCount;
    }

    public String getLabel(int index) {
        return labels[index];
    }

    public EdgeNode getNeighbors(int index) {
        return adj[index];
    }
}