package p3.minimumSpanningTree;

import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import p3.graph.Edge;
import p3.graph.Graph;
import p3.graph.WeightedAdjacencyMatrix;

import java.util.*;
//MST-Kruskal(G,w) // G=(V,E) undirected, connected graph w weight function
//    1 A=∅
//    2 FOREACH v in V DO set(v)={v};
//    3 Sort edges according to weight in nondecreasing order
//    4 FOREACH {u,v} in E according to order DO
//        5 IF set(u)!=set(v) THEN
//            6 A = A ∪{{u,v}}
//            7 UNION(G,u,v);
//    8 return A

public class KruskalSolver {

    /**
     * The class {@link KruskalSolver} should not be created.
     */
    @DoNotTouch
    private KruskalSolver() {
        // do nothing
    }


    /**
     * Returns a {@link List} of edges (and nodes) that are in the graph and sorted according to weight.
     *
     * @param edges The specified set of edges
     * @return The list of edges (and nodes) that are in the graph and sorted according to weight.
     *
     * @param <N> The node type
     */
    @StudentImplementationRequired
    public static <N> List<Edge<N>> sorted(final @NotNull Set<Edge<N>> edges) {
        // TODO: Task H1 (a)
        List<Edge<N>> sortedEdges = new ArrayList<>(edges);
        sortedEdges.sort(Comparator.comparing(Edge::weight));
        return sortedEdges;
    }


    /**
     * This static method performs a set union of two specified {@link Set sets}.
     * It eliminates all duplicates.
     *
     * @param a The first set
     * @param b The second set
     * @return The union of both sets.
     * @param <N> The generic parameter of the set.
     */
    @StudentImplementationRequired
    public static <N> Set<N> union(final @NotNull Set<N> a, final @NotNull Set<N> b) {
        // TODO: Task H1 (b)
        Set<N> union = new HashSet<>(a);
        union.addAll(b);
        return union;
    }


    @StudentImplementationRequired
    public static <N> Set<Edge<N>> solve(final @NotNull Graph<N> graph) {
        // TODO: Task H2 (a)
        Set<Edge<N>> edges = new HashSet<>();
        List<Edge<N>> sortedEdges = sorted(graph.getEdges());
        Map<N, Set<N>> nodeSets = new HashMap<>();
        for (N node : graph.getNodes()) {
            Set<N> initialSet = new HashSet<>();
            initialSet.add(node);
            nodeSets.put(node, initialSet);
        }
        for (Edge<N> edge : sortedEdges) {
            N u = edge.from();
            N v = edge.to();

            Set<N> setU = nodeSets.get(u);
            Set<N> setV = nodeSets.get(v);
            if (!setU.equals(setV)) {
                edges.add(edge);
                Set<N> union = union(setU, setV);
                for (N node : union) {
                    nodeSets.put(node, union);
                }
            }
        }
        return edges;
    }


    @StudentImplementationRequired
    public static WeightedAdjacencyMatrix getResultAsAdjacencyMatrix( final @NotNull Graph<Integer> graph ) {
        // TODO: Task H2 (b)
        Set<Edge<Integer>> edges = solve(graph);
        WeightedAdjacencyMatrix adjacencyMatrix = new WeightedAdjacencyMatrix(graph.getNodes().size());

        for (Edge<Integer> edge : edges) {
            adjacencyMatrix.addEdge(edge.from(), edge.to(), edge.weight());
        }
        return adjacencyMatrix;
    }
} // end of class
