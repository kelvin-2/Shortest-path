import java.util.ArrayList;
import java.util.List;

public class Vertex {
    String name;
    boolean explored;
    List<Edge> edges;

    public Vertex(String name) {
        this.name = name;
        this.explored = false;
        this.edges = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isExplored() {
        return explored;
    }

    public void setExplored() {
        this.explored = true;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void addEdge(Edge e) {

        edges.add(e);
    }
}
