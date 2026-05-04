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
    public void dfs(Vertex v) {
        if(v==null || v.explored){
            return;
        }
        v.setExplored();//we exploxing this edge now mark as explored
        visitOrder.add(v);

        for(Edge edge :v.getEdges() ){
            //checking if the neighbor is explored
            if(edge.getOther(v).isExplored()){
                edge.setType("back");
                continue;
            }
            else{
                edge.setType("discovery");
                dfs(edge.getOther(v));

            }
        }

    }

    // TO DO: method builds adjacency matrix from adjacency list (after dfs has been performed)
    public void buildMatrix() {
        int n= vertices.size();
        int [][] matrix =new int[n] [n];
        setMatrix(matrix);

        for(Edge edge :edges){
            if("discovery".equals(edge.getType())) {
                int row = getIndexOfVertex(edge.getFrom().getName());
                int col = getIndexOfVertex(edge.getTo().getName());
                matrix[row][col] = 1;
            }
        }
        // Each node can reach itself
        for (int i = 0; i < n; i++) {
            matrix[i][i] = 1;
        }
    }

    // TO DO: method copmutes the transitive closure of the graph (matrix representation)
    public int[][] floydWarshall() {
        int [][] matrix= getMatrix();
        int n = vertices.size();
        //k is the intermidate vertex like the midle node
        for (int k = 0; k <n; k++){
            for (int i = 0; i<n; i++){
                for (int j=0;j<n;j++){
                    if(matrix[i][k]==1&&matrix[k][j]==1){
                        matrix[i][j]=1;
                    }
                }
            }
        }

        return matrix;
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
