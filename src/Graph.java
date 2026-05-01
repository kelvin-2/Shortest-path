import java.util.ArrayList;
import java.util.List;

public class Graph {

    private List<Vertex> vertices;   // V
    private List<Edge> edges;        // E
    private List<Vertex> visitOrder; // order of vertices visited during DFS
    private int[][] matrix;          // adjacency matrix

    public Graph() {
        vertices = new ArrayList<>();
        edges = new ArrayList<>();
        visitOrder = new ArrayList<>();
    }

    // Do not change or remove this method
    // method adds vertex to vertices list
    public void addVertex(Vertex v) {
        vertices.add(v);
    }

    // Do not change or remove this method
    // method adds edge to edges list and updates vertex adjacency list
    public void addEdge(Vertex u, Vertex v) {
        Edge e = new Edge(u, v);

        edges.add(e);          
        u.getEdges().add(e);   
        v.getEdges().add(e);   
    }

    // TO DO: method performs a dfs traversal from vertex v, labeling vertices and maintaining a visit order
    public void dfs(Vertex v) {}

    // TO DO: method builds adjacency matrix from adjacency list (after dfs has been performed)
    public void buildMatrix() {}

    // TO DO: method copmutes the transitive closure of the graph (matrix representation)
    public int[][] floydWarshall() {
        return null;
    }

    // Do not change or remove this method
    // helper method: returns index of given vertex in vertices list
    private int getIndexOfVertex(String name) {
    for (int i = 0; i < vertices.size(); i++) {
        if (vertices.get(i).getName().equals(name)) {
            return i;
        }
    }
    return -1;
    }

    // GETTERS AND SETTER - do not change

    public Vertex getVertexByName(String name) {
        for (Vertex v : vertices) {
            if (v.getName().equals(name)) {
                return v;
            }
        }
        return null;
    }

    public List<Vertex> getVertices() {
        return vertices;
    }

    public List<Vertex> getVisitOrderList(){
        return visitOrder;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public int[][] getMatrix() {
        return matrix;
    }

    public void setMatrix(int[][] matrix) {
        this.matrix = matrix;
    }

}
