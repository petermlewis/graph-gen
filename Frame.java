import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static java.awt.SystemColor.window;

// Driver Class
public class Frame {
    // Main Function
    public void drawFrame(Node[] allNodes, int[][] adjacencyMatrix) {
        // Creating instance of JFrame
        JFrame frame = new JFrame("starting point");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Canvas canvas = new Canvas(allNodes, adjacencyMatrix);

        frame.add(canvas);

        // 400 width and 500 height
        frame.setSize(1000, 700);

        // making the frame visible
        frame.setVisible(true);
    }
}

