import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NodesTest {

    @Test
    void getAdjacent() {
        //checks if adjacent nodes are correctly returned
        Nodes node1 = new Nodes(1,0,0, State.Start);
        Nodes node2 = new Nodes(2,1,0, State.Neither);

        Nodes[] adjacent = {node2};
        node1.setAdjacent(adjacent);

        assertArrayEquals(adjacent, node1.getAdjacent());
    }

    @Test
    void setAdjacent() {
        //checks if adjacent nodes are correctly stored
        Nodes node1 = new Nodes(1,0,0, State.Start);
        Nodes node2 = new Nodes(2,1,0, State.Neither);

        Nodes[] adjacent = {node2};
        node1.setAdjacent(adjacent);

        assertSame(node2, node1.getAdjacent()[0]);
    }

    @Test
    void getState() {
        //Checks if class correctly stores Start Node
        Nodes node1 = new Nodes(1,0,0, State.Start);

        assertEquals(State.Start, node1.getState());
    }

    @Test
    void isVisited() {
        //checks if visited node is stored
        Nodes node = new Nodes(1,0,0, State.Start);

        assertFalse(node.isVisited());
    }

    @Test
    void setVisited() {
        //checks storage of node visited state
        Nodes node = new Nodes(1,0,0, State.Neither);

        node.setVisited(true);

        assertTrue(node.isVisited());
    }

    @Test
    void setPartOfSolution() {
        //checks if part of solution node is stored correctly
        Nodes node = new Nodes(1,0,0, State.Neither);

        node.setPartOfSolution(true);

        assertTrue(node.isPartOfSolution());
    }
}