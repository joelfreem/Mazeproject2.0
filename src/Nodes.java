public class Nodes {

    private int nodeId;
// JS: Very good idea to store these!
    private Nodes[] adjacent;
// JS: One letter variable names are deadly for class members.  Very tough then to search
// int he editor.  Consider using something more dignified: xcoord, xvalue, etc.  
    private int x;
    private int y;
    private boolean visited;

// JS: being "part of solution" does not say as much as it could. 
// Consider identifying the preceding node. 
    private boolean partOfSolution;
    private State state;

    public Nodes(int nodeId, int x, int y, State state) {
        this.nodeId = nodeId;
        this.x = x;
        this.y = y;
        this.state = state;

        visited = false;
        partOfSolution = false;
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
    public void setPartOfSolution(boolean partOfSolution) {
        this.partOfSolution = partOfSolution;
    }
    public boolean isPartOfSolution() {
        return partOfSolution;
    }
}
