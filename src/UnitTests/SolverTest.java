import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolverTest {

    @Test
    void escapePathFinder() {
        //Marks nodes as part of solution
        Nodes start = new Nodes(1,0,0, State.Start);
        Nodes middle = new Nodes(2,1,0, State.Neither);
        Nodes end = new Nodes(3,2,0, State.End);

        start.setAdjacent(new Nodes[]{middle});
        middle.setAdjacent(new Nodes[]{end});
        end.setAdjacent(new Nodes[0]);
        Nodes[] path = new Nodes[3];
        path[0] = start;

        Solver solver = new Solver();

        assertTrue(start.isPartOfSolution());
        assertTrue(middle.isPartOfSolution());
        assertTrue(end.isPartOfSolution());
    }

    @Test
    void escapeNoSolution() {
        //Checks output if no solution is found
        Nodes start = new Nodes(1,0,0, State.Start);
        Nodes deadEnd = new Nodes(2,1,0, State.Neither);

        start.setAdjacent(new Nodes[]{deadEnd});
        deadEnd.setAdjacent(new Nodes[0]);

        Nodes[] path = new Nodes[2];
        path[0] = start;

        Solver solver = new Solver();

        assertFalse(solver.escape(path));
    }

    @Test
    void escapeStartisEnd() {
        //checks if start node is also end node
        Nodes start = new Nodes(1,0,0, State.End);

        Nodes[] path = new Nodes[1];
        path[0] = start;

        Solver solver = new Solver();

        assertTrue(solver.escape(path));

        assertTrue(start.isPartOfSolution());
    }
}