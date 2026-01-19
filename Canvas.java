import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Canvas extends JComponent {

    private Node[] allNodes;
    private int[][] adjMatrix;

    public Canvas(Node[] allNodes, int[][] adjMatrix){
        this.adjMatrix = adjMatrix;
        this.allNodes = allNodes;
    }

    //adjacency matrix, for drawing the connections of nodes????

    /*
    0000000
    0001000
    0000000
    0100000
    0000000
    0000000
    0000000

    this shows that the only edge is between Nodes 1 and 3
    notice the line of symmetry along the diagonal
    so only need to read on diagonal half of it

    for (int i = 0; i < adjMatrix; i++){
        for (int j = i; j < adjMatrix; j++){
            //this traverses only the part above the line of symmetry
        }
    }
    *
    * */

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Set rendering hints for smooth lines
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Set line color and thickness
        g2d.setColor(Color.BLACK);
        g2d.setBackground(Color.pink);
        g2d.setStroke(new BasicStroke(5)); // Line thickness = 2

        //just drawing dots, so start and end X and Y will be the same
        for (int i=0; i < allNodes.length; i++){

            int startY = (int) ((allNodes[i].getCoords()[0])) ;
            int startX = (int) ((allNodes[i].getCoords()[1]) );

            int endY = startY ;
            int endX = startX;

            g.drawLine(startX, startY, endX, endY);

            String xCoord = String.valueOf(endX);
            String yCoord = String.valueOf(endY);

            g.drawString(xCoord,endX,endY);
            g.drawString(yCoord, endX+30, endY);
        }


        //draws a line between teh 2 closest points

        //draws lines based on an adjacency matrix
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(2));

        //this traverses only the part above the line of symmetry
        for (int i = 0; i < adjMatrix.length; i++){
            for (int j = i+1; j < adjMatrix[0].length; j++){
                //if the row and column share an edge
                if (adjMatrix[i][j] == 1){
                    int startY = (int) (allNodes[i].getX()) ;
                    int startX = (int) (allNodes[i].getY());

                    int endY = (int) (allNodes[j].getX());
                    int endX = (int) (allNodes[j].getY());

                    g.drawLine(startX, startY, endX, endY);

                }
            }
        }
    }
}

