import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Prims current = new Prims();

        current.generateRandomPoints(30, 600, 800);

        //initial points of MST
        current.findClosestNodes();
        //completes MST
        while (current.getNotInMST().size() > 0) {
            current.findClosestNodeToMST();
        }

        //adds additional roads, connecting branches of the MST
        EdgeAdder newRoads = new EdgeAdder(current.getAdjacencyMatrix(), current.getMapOfCoords());

        int[][] adjMat = current.getAdjacencyMatrix();

        //for all nodes, add a number of neighbours such that the total is 4
        for (int j = 0; j < adjMat.length; j++) {
            int numberOfLines = newRoads.getNumberOfEdges(j);

            for (int i = j+1; i < adjMat.length; i++) {
                if (numberOfLines < 5) {
                    if (newRoads.isEdgeValid(j, i)) {
                        newRoads.addEdge(j, i);
                        numberOfLines++;
                    }
                }
            }
        }
        current.draw();

    }
}