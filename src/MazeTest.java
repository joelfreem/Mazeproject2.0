import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MazeTest {
    @Test
    public void testMaze(){

        Nodes start = new Nodes(1,0,0, State.Start);
        Nodes end = new Nodes(2,5,5, State.End);
        Nodes middle = new Nodes(3,2,2, State.Neither);

        Nodes[] nodes = {start,middle,end};

        Arcs[] arc = new Arcs[0];

        Maze maze = new Maze(nodes, arc, start,end);

        //Stores correct node
        assertArrayEquals(nodes, maze.getNodes());
        //Stores correct arc
        assertArrayEquals(arc, maze.getArchs());
        //checks if correct start node was stored
        assertEquals(start, maze.getStartNode());
        //checks if correct end node was stored
        assertEquals(end, maze.getEndNode());

    }

}