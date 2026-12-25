package uts.narkotika;

import uts.narkotika.struktur.Graph;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GraphTest {

    @Test
    void testBfsDfsAndInvariant() {
        Graph g = new Graph(6);
        g.addVertex("P1");
        g.addVertex("P2");
        g.addVertex("P3");
        g.addVertex("P4");
        g.addVertex("P5");
        g.addVertex("P6");

        g.addEdge("P1", "P2", 1);
        g.addEdge("P1", "P3", 2);
        g.addEdge("P2", "P4", 1);
        g.addEdge("P3", "P5", 3);
        g.addEdge("P4", "P6", 2);

        assertTrue(g.validateInvariant());
        assertEquals(6, g.getVertexCount());
        assertEquals(5, g.getEdgeCount());

        String[] bfs = g.bfs("P1");
        String[] dfs = g.dfs("P1");

        assertEquals(6, bfs.length);
        assertEquals(6, dfs.length);
        assertEquals("P1", bfs[0]);
        assertEquals("P1", dfs[0]);
    }

    @Test
    void testPrimMst() {
        Graph g = new Graph(4);
        g.addVertex("P1");
        g.addVertex("P2");
        g.addVertex("P3");
        g.addVertex("P4");

        g.addEdge("P1", "P2", 1);
        g.addEdge("P1", "P3", 4);
        g.addEdge("P2", "P3", 2);
        g.addEdge("P2", "P4", 5);
        g.addEdge("P3", "P4", 3);

        Graph.MstResult mst = g.primMst("P1");
        // MST memilih edge: P1-P2 (1), P2-P3 (2), P3-P4 (3) -> total 6
        assertEquals(3, mst.edges.length);
        assertEquals(6, mst.totalWeight);
    }
}