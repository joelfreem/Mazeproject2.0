import javax.swing.*;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Line2D;
import javax.swing.JPanel;


public class MazeDraw extends JPanel {
    // The maze being drawn; provided to constuctor
    private Maze maze;

    // Size of nodes of screen, in user space coordinates
    private final int nodeSize = 20;

    public MazeDraw( Maze mz ) {
        maze = mz;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast the standard Graphics object to Graphics2D
        Graphics2D g2d = (Graphics2D) g;

        // Enable anti-aliasing for smoother shapes and text
        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        Space[] spaces = maze.getSpaceList();

        // Loop through list of arcs.
        // We presume these are accessible in some way through the maze object.
        for (EACH ARC) {

            // (x0,yo) and (x1, y1) are the coordinates of the nodes at
            // each end of the arc. These are stored in the nodes file.
            drawArc( g2d, 0, 0, 100, 100 );
        }

        // Loop through list of nodes, draw all nodes
        // Nodes are drawn after arcs so that node shapes appear on top.
        // x and y coordinates are from nodes file.
        // Color of node should be set according to node's role:
        // start, end, in the path, not in the path.
        // The Color class has many predefined colors like Color.GREEN, Color.BLUE, Color.RED, etc.
        for (EACH NODE) {

            // You can draw as either circles or squares,
            // or if you prefer, a shape of your own devising.
            drawCircleNode( g2d, xcoordinate, ycoordinate, color);
        }
    }

    // Currently we are not using this routine; suppress the warning to that effect.
    @SuppressWarnings("unused")
    private void drawSquareNode( Graphics2D g2d, int xcoord, int ycoord, Color color) {
        Rectangle2D rect = new Rectangle2D.Double( xcoord, ycoord, nodeSize, nodeSize);
        g2d.setColor( color );
        g2d.fill(rect);
    }

    private void drawCircleNode( Graphics2D g2d,  int xcoord, int ycoord, Color color ) {
        Ellipse2D ellipse = new Ellipse2D.Double( xcoord, ycoord, nodeSize, nodeSize);
        g2d.setColor( color );
        g2d.fill(ellipse);
    }

    private void drawArc( Graphics2D g2d, int x0, int y0, int x1, int y1 ) {
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(2.0f));
        // Line endpoints offset by half the size value so they land in centers of nodes
        g2d.draw( new Line2D.Double(x0+nodeSize/2, y0+nodeSize/2, x1+nodeSize/2, y1+nodeSize/2) );
    }

}
