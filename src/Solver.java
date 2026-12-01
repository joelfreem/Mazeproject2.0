
// JS: Please delete this.  This is getting imported and messing you up. 
// It refers to a Node class that exists in a standard Java library. 
import org.w3c.dom.Node;

public class Solver {

    // JS: You logic is good here, but you need not pass in the entire path.
    // The path can be tracked implicitly in the node objects, by having each node
    // store the previous node in the path.  This is very like your 'setPartOfSolution.'
    // Your recursion logic is quite correct!
    public boolean escape(Nodes[] path){
        int lastIndex =0;

        for(int i = 0; i< path.length; i++){
            if (path[i] !=null){
                lastIndex = i;
            }
        }

        Nodes cur = path[lastIndex];

        cur.setVisited(true);

        if(cur.getState() == State.End){
            cur.setPartOfSolution(true);
            return true;
        }

        for(Nodes n: cur.getAdjacent()){
            if(n != null && !n.isVisited()){
                path[lastIndex + 1] = n;

                boolean solved = escape(path);

                if (solved) {
                    cur.setPartOfSolution(true);
                    return true;
                }
                path[lastIndex + 1] = null;
            }

        }
        return false;
    }
}
