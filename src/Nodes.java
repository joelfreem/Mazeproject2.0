public class Nodes {

    public Enum State {
        Start,
        End,
        Neither,
    }
    private int nodeId;
    private Nodes[] adjacent;
    private int xcoord;
    private int ycoord;
    private boolean visited;
    private boolean correctPath;
    private State state;

    public Nodes(int nodeId, int x, int ycoord, State state) {
        this.nodeId = nodeId;
        this.xcoord = x;
        this.ycoord = ycoord;
        this.state = state;

        visited = false;
        correctPath = false;
    }
    public Nodes[] getAdjacent() {
        return adjacent;
    }
    public void setAdjacent(Nodes[] adjacent) {
        this.adjacent = adjacent;
    }
    public State getState() {
        return state;
    }
    public boolean isVisited() {
        return visited;
    }
    public void setVisited(boolean visited) {
        this.visited = visited;
    }
    public void setCorrectPath(boolean correctPath) {
        this.correctPath = correctPath;
    }
    public boolean isCorrectPath() {
        return correctPath;
    }
    public int getNodeId() {
        return nodeId;
    }
    public int getXcoord() {
        return xcoord;
    }
    public int getYcoord() {
        return ycoord;
    }
}
