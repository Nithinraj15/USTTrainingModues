import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Objects;

class Vertex {
	private String id;
	private String name;

	public Vertex(String id, String name) {
		// Your code here
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	@Override
	public boolean equals(Object o) {
		// Your code here
		return false;
	}

	@Override
	public int hashCode() {
		// Your code here
		return 0;
	}
}

public class Graph {
	private Set<Vertex> vertices;
	private Map<Vertex, Set<Vertex>> adjacencyList;

	public Graph() {
		this.vertices = new HashSet<>();
        this.adjacencyList = new HashMap<>();
	}

	public void addVertex(Vertex vertex) {
		vertices.add(vertex);
	}

	public boolean addEdge(Vertex source, Vertex destination) {
		adjacencyList.putIfAbsent(source,new HashSet<>()) ;
        return adjacencyList.get(source).add(destination);
	}

	public boolean removeVertex(Vertex vertex) {
		if(vertices.contains(vertex)){
		return vertices.remove(vertex);
        } 
    return false;
	}

	public Set<Vertex> getNeighbors(Vertex vertex) {
		
		return adjacencyList.getOrDefault(vertex, new HashSet<>());
	}

	public int getVertexCount() {
		return vertices.size();
	}
}