public class Maze {
    private Nodes[] nodes;
    private Arcs[] arches;
    private Nodes startNode;
    private Nodes endNode;

    public Maze(Nodes[] nodes, Arcs[] arches, Nodes startNode, Nodes endNode) {
        this.nodes = nodes;
        this.arches = arches;
        this.startNode = startNode;
        this.endNode = endNode;
    }
    //for testing
    public Nodes[] getNodes() {
        return nodes;
    }

    public Arcs[] getArchs() {
        return arches;
    }

    public Nodes getStartNode() {
        return startNode;
    }
    public Nodes getEndNode() {
        return endNode;
    }
}
