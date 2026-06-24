import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

public class GraphExample {
    public static void main(String[] args) {
        // Create the graph
        Graph<String, DefaultEdge> g = new SimpleGraph<>(DefaultEdge.class);

        // Declare vertex strings
        String v1 = "v1";
        String v2 = "v2";

        // Add vertices
        g.addVertex(v1);
        g.addVertex(v2);

        // Add the edge between v1 and v2
        g.addEdge(v1, v2);

        // Optional: print the graph to verify
        System.out.println(g.toString());
    }
}
import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

public class GraphExample {
    public static void main(String[] args) {
        // Create the graph
        Graph<String, DefaultEdge> g = new SimpleGraph<>(DefaultEdge.class);

        // Declare vertex strings
        String v1 = "v1";
        String v2 = "v2";

        // Add vertices
        g.addVertex(v1);
        g.addVertex(v2);

        // Add the edge between v1 and v2
        g.addEdge(v1, v2);

        // Optional: print the graph to verify
        System.out.println(g.toString());
    }
}
