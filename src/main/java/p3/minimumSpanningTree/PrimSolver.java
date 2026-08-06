package p3.minimumSpanningTree;

import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import p3.graph.Edge;
import p3.graph.Graph;
import p3.graph.WeightedAdjacencyMatrix;

import java.util.*;
//MST-Prim(G,w,r) // r root in V, MST given through v.pred values
//    1 FOREACH v in V DO {v.key=∞; v.pred=NIL;}
//    2 r.key=-∞; Q=V;
//    3 WHILE !isEmpty(Q) DO
//        4 u=EXTRACT-MIN(Q); //smallest key value
//        5 FOREACH v in adj(u) DO
//            6 IF v∈Q and w({u,v})<v.key THEN
//                7 v.key=w({u,v});
//                8 v.pred=u;

public class PrimSolver {

    @DoNotTouch
    private PrimSolver() {
        // do nothing
    }

    /**
     * This attribute represents the number infinite as integer.
     */
    @DoNotTouch
    public static final int INFINITE = Integer.MAX_VALUE;

    /**
     * This attribute represents the number minus infinite as integer.
     */
    @DoNotTouch
    public static final int MINUS_INFINITE = Integer.MIN_VALUE;


    @StudentImplementationRequired
    public static <N> N extractMin(final @NotNull Map<N, Integer> map) {
        // TODO: Task H1 (c)
        if (map.isEmpty()) {
            return null;
        }

        N min = null;
        int minValue = Integer.MAX_VALUE;
        boolean first = true;

        for (Map.Entry<N, Integer> entry : map.entrySet()) {
            if (first || entry.getValue() < minValue) {
                minValue = entry.getValue();
                min = entry.getKey();
                first = false;
            }
        }
        if (min != null) {
            map.remove(min);
        }
        return min;
    }


    @StudentImplementationRequired
    public static WeightedAdjacencyMatrix solve(final @NonNull Graph<Integer> graph, final Integer root) {
        // TODO: Task H3
        WeightedAdjacencyMatrix inputMatrix = new WeightedAdjacencyMatrix(graph.getNodes().size());
        WeightedAdjacencyMatrix mst = new WeightedAdjacencyMatrix(graph.getNodes().size());

        for (Edge<Integer> edge : graph.getEdges()) {
            inputMatrix.addEdge(edge.from(), edge.to(), edge.weight());
        }

        Map<Integer, Integer> Q = new HashMap<>();
        Map<Integer, Integer> pred = new HashMap<>();

        for (Integer v : graph.getNodes()) {
            Q.put(v, INFINITE);
            pred.put(v, null);
        }

        Q.put(root, -INFINITE);

        while (!Q.isEmpty()) {
            Integer u = extractMin(Q);
            Q.remove(u);

            for (int v : inputMatrix.getAdjacentIndices(u)) {
                int weight = inputMatrix.getMatrix()[u][v];
                if (Q.containsKey(v) && weight < Q.get(v)) {
                    Q.put(v, weight);
                    pred.put(v, u);
                }
            }
        }

        for (Integer v : graph.getNodes()) {
            Integer p = pred.get(v);
            if (p != null) {
                mst.addEdge(p, v, inputMatrix.getMatrix()[p][v]);
            }
        }
        return mst;
    }
} // end of class
